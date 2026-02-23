package PsicoAtrio.crudAtrio.entity;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class DashboardPacienteDTO {

    private List<Aluno> pacientesDoDia;
    private List<Aluno> pacientesAtrasados;
    private List<Aluno> pacientesPendentes;

}