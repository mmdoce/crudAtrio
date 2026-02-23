package PsicoAtrio.crudAtrio.entity;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class PerfilAlunoDTO {

    private Aluno aluno;

    private Anaminese anaminese;

    private List<Sessao> historicoSessoes;

    private Sessao ultimaSessao;

}