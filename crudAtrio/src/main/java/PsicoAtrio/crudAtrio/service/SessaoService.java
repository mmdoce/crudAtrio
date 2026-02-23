package PsicoAtrio.crudAtrio.service;

import PsicoAtrio.crudAtrio.entity.*;
import PsicoAtrio.crudAtrio.repository.AlunoRepository;
import PsicoAtrio.crudAtrio.repository.AnamineseRepository;
import PsicoAtrio.crudAtrio.repository.HistoricoTratamentoRepository;
import PsicoAtrio.crudAtrio.repository.SessaoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class SessaoService {

    private final SessaoRepository sessaoRepository;
    private final AlunoRepository alunoRepository;
    private final HistoricoTratamentoRepository historicoRepository;
    private final AnamineseRepository anamineseRepository;

    public SessaoService(
            SessaoRepository sessaoRepository,
            AlunoRepository alunoRepository,
            HistoricoTratamentoRepository historicoRepository,
            AnamineseRepository anamineseRepository) {

        this.sessaoRepository = sessaoRepository;
        this.alunoRepository = alunoRepository;
        this.historicoRepository = historicoRepository;
        this.anamineseRepository = anamineseRepository;
    }

    public Sessao criarSessao(Long alunoId, Sessao sessao) {

        // 🔒 Bloqueia criação sem anamnese
        Optional<Anaminese> anamnese =
                anamineseRepository.findByAlunoAlunoId(alunoId);

        if (anamnese.isEmpty()) {
            throw new RuntimeException(
                    "Não é possível criar sessão sem anamnese cadastrada.");
        }

        // Busca aluno
        Aluno aluno = alunoRepository.findById(alunoId)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado."));

        // Busca histórico ativo
        HistoricoTratamento historico = historicoRepository
                .findByAlunoAlunoIdAndDataSaidaIsNull(alunoId)
                .orElseThrow(() -> new RuntimeException("Aluno não possui tratamento ativo."));

        sessao.setAluno(aluno);
        sessao.setHistoricoTratamento(historico);

        // Define data da sessão se não vier do frontend
        if (sessao.getDataSessao() == null) {
            sessao.setDataSessao(LocalDate.now());
        }

        // Calcula próxima sessão (15 dias depois)
        sessao.setDataProximaSessao(
                sessao.getDataSessao().plusDays(15)
        );

        return sessaoRepository.save(sessao);
    }

    public Sessao buscarPorId(Long id) {
        return sessaoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sessão não encontrada."));
    }

    public List<Sessao> listarSessoesDoAluno(Long alunoId){
        return sessaoRepository
                .findByAlunoAlunoIdOrderByDataSessaoDesc(alunoId);
    }

    // 🔥 Pacientes sugeridos para atendimento hoje
    public List<Aluno> listarPacientesParaAtendimento() {

        LocalDate hoje = LocalDate.now();

        List<Aluno> resultado = new ArrayList<>();

        for (Aluno aluno : alunoRepository.findAll()) {

            Optional<Sessao> ultimaSessao =
                    sessaoRepository
                            .findTopByAlunoAlunoIdOrderByDataSessaoDesc(
                                    aluno.getAlunoId()
                            );

// Proteção contra null
            if (ultimaSessao == null || ultimaSessao.isEmpty()) {
                resultado.add(aluno);
                continue;
            }

            LocalDate limite = ultimaSessao.get()
                    .getDataSessao()
                    .plusDays(15);

            if (!limite.isAfter(hoje)) {
                resultado.add(aluno);
            }
        }

        return resultado;
    }

    public DashboardPacienteDTO montarDashboard() {

        LocalDate hoje = LocalDate.now();

        List<Aluno> pacientesDoDia = new ArrayList<>();
        List<Aluno> pacientesAtrasados = new ArrayList<>();
        List<Aluno> pacientesPendentes = new ArrayList<>();

        for (Aluno aluno : alunoRepository.findAll()) {

            Optional<Sessao> ultimaSessao =
                    sessaoRepository
                            .findTopByAlunoAlunoIdOrderByDataSessaoDesc(
                                    aluno.getAlunoId()
                            );

            if (ultimaSessao == null || ultimaSessao.isEmpty()) {
                pacientesPendentes.add(aluno);
                continue;
            }

            LocalDate limite =
                    ultimaSessao.get().getDataSessao().plusDays(15);

            if (limite.isEqual(hoje)) {
                pacientesDoDia.add(aluno);
            }
            else if (limite.isBefore(hoje)) {
                pacientesAtrasados.add(aluno);
            }
            else {
                pacientesPendentes.add(aluno);
            }
        }

        DashboardPacienteDTO dto = new DashboardPacienteDTO();
        dto.setPacientesDoDia(pacientesDoDia);
        dto.setPacientesAtrasados(pacientesAtrasados);
        dto.setPacientesPendentes(pacientesPendentes);

        return dto;
    }

}