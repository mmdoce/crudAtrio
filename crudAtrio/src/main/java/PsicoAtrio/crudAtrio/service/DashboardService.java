package PsicoAtrio.crudAtrio.service;

import PsicoAtrio.crudAtrio.entity.Aluno;
import PsicoAtrio.crudAtrio.entity.DashboardPacienteDTO;
import PsicoAtrio.crudAtrio.entity.Sessao;
import PsicoAtrio.crudAtrio.repository.AlunoRepository;
import PsicoAtrio.crudAtrio.repository.SessaoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class DashboardService {

    private final SessaoRepository sessaoRepository;
    private final AlunoRepository alunoRepository;

    public DashboardService(
            SessaoRepository sessaoRepository,
            AlunoRepository alunoRepository) {

        this.sessaoRepository = sessaoRepository;
        this.alunoRepository = alunoRepository;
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
                    ultimaSessao.get()
                            .getDataSessao()
                            .plusDays(15);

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


        return dto;
    }
}