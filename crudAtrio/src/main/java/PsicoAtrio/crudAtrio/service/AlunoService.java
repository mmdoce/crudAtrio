package PsicoAtrio.crudAtrio.service;

import PsicoAtrio.crudAtrio.DTO.FichaAlunoDTO;
import PsicoAtrio.crudAtrio.entity.*;
import PsicoAtrio.crudAtrio.repository.AlunoRepository;
import PsicoAtrio.crudAtrio.repository.AnamineseRepository;
import PsicoAtrio.crudAtrio.repository.HistoricoTratamentoRepository;
import PsicoAtrio.crudAtrio.repository.SessaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class AlunoService {

    private final AlunoRepository alunoRepository;
    private final HistoricoTratamentoRepository historicoRepository;

    public AlunoService(AlunoRepository alunoRepository,
                        HistoricoTratamentoRepository historicoRepository) {
        this.alunoRepository = alunoRepository;
        this.historicoRepository = historicoRepository;
    }

    // ✅ Criar aluno + criar primeiro tratamento automaticamente
    public Aluno criarAluno(Aluno aluno) {

        aluno.setAlunoCadastro(LocalDate.now().atStartOfDay());

        // salva primeiro o aluno
        Aluno alunoSalvo = alunoRepository.save(aluno);

        // cria tratamento ativo
        HistoricoTratamento historico = new HistoricoTratamento();
        historico.setAluno(alunoSalvo);
        historico.setDataEntrada(LocalDate.now());
        historico.setDataSaida(null);

        historicoRepository.save(historico);

        return alunoSalvo;
    }

    // 🔎 Buscar aluno por id
    public Aluno buscarPorId(Long id) {
        return alunoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado"));
    }


    public HistoricoTratamento iniciarNovoTratamento(Long alunoId) {

        // Verifica se já existe tratamento ativo
        if (historicoRepository.findByAlunoAlunoIdAndDataSaidaIsNull(alunoId).isPresent()) {
            throw new RuntimeException("Já existe tratamento ativo para este aluno.");
        }

        Aluno aluno = alunoRepository.findById(alunoId)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado"));

        HistoricoTratamento novo = new HistoricoTratamento();
        novo.setAluno(aluno);
        novo.setDataEntrada(LocalDate.now());
        novo.setDataSaida(null);

        return historicoRepository.save(novo);
    }

    public void encerrarTratamento(Long alunoId) {

        HistoricoTratamento ativo = historicoRepository
                .findByAlunoAlunoIdAndDataSaidaIsNull(alunoId)
                .orElseThrow(() -> new RuntimeException("Nenhum tratamento ativo encontrado."));

        ativo.setDataSaida(LocalDate.now());

        historicoRepository.save(ativo);
    }

    public List<Aluno> listarAlunos(){
        return alunoRepository.findAll();
    }

    public Aluno buscarAlunoPorId(Long id){
        return alunoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado"));
    }

    public Aluno atualizarAluno(Long id, Aluno aluno){
        Aluno alunoExistente = alunoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado"));

        alunoExistente.setAlunoNome(aluno.getAlunoNome());
        alunoExistente.setAlunoDocumento(aluno.getAlunoDocumento());

        return alunoRepository.save(alunoExistente);
    }

    public void deletarAluno(Long id){
        alunoRepository.deleteById(id);
    }
    @Autowired
    private AnamineseRepository anamineseRepository;

    @Autowired
    private SessaoRepository sessaoRepository;

    public PerfilAlunoDTO buscarPerfilAluno(Long alunoId){

        Aluno aluno = alunoRepository.findById(alunoId)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado"));

        Anaminese anaminese =
                anamineseRepository.findByAlunoAlunoId(alunoId)
                        .orElse(null);
        List<Sessao> sessoes =
                sessaoRepository.findByAlunoAlunoIdOrderByDataSessaoDesc(alunoId);

        Sessao ultimaSessao =
                sessoes.isEmpty() ? null : sessoes.get(0);

        PerfilAlunoDTO dto = new PerfilAlunoDTO();

        dto.setAluno(aluno);
        dto.setAnaminese(anaminese);
        dto.setHistoricoSessoes(sessoes);
        dto.setUltimaSessao(ultimaSessao);

        return dto;

    }

    public FichaAlunoDTO buscarFichaAluno(Long alunoId){

        Aluno aluno = alunoRepository.findById(alunoId)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado"));

        Anaminese anamnese = anamineseRepository
                .findByAlunoAlunoId(alunoId)
                .orElse(null);

        List<Sessao> sessoes = sessaoRepository
                .findByAlunoAlunoIdOrderByDataSessaoDesc(alunoId);

        return new FichaAlunoDTO(aluno, anamnese, sessoes);
    }


}