package PsicoAtrio.crudAtrio.DTO;

import PsicoAtrio.crudAtrio.entity.Aluno;
import PsicoAtrio.crudAtrio.entity.Anaminese;
import PsicoAtrio.crudAtrio.entity.Sessao;

import java.util.List;

public class FichaAlunoDTO {

    private Aluno aluno;
    private Anaminese anamnese;
    private List<Sessao> sessoes;

    public FichaAlunoDTO(Aluno aluno,
                         Anaminese anamnese,
                         List<Sessao> sessoes) {

        this.aluno = aluno;
        this.anamnese = anamnese;
        this.sessoes = sessoes;
    }

    public Aluno getAluno() { return aluno; }
    public Anaminese getAnamnese() { return anamnese; }
    public List<Sessao> getSessoes() { return sessoes; }
}