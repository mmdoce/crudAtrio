package PsicoAtrio.crudAtrio.entity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import org.hibernate.annotations.AnyDiscriminatorImplicitValues;
import org.springframework.boot.autoconfigure.web.WebProperties;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "tb_alunos")
public class Aluno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long alunoId;
    private String alunoNome;
    private LocalDate alunoDataNascimento;
    private String alunoDocumento;
    private LocalDateTime alunoCadastro = LocalDateTime.now();
    private LocalDate alunoDataChegada; //(exclui a data de entrada caso ela volte)
    private LocalDate alunoDataSaida;

    @JsonIgnore
    @OneToMany(mappedBy = "aluno", cascade = CascadeType.ALL)
    private List<HistoricoTratamento> historicos;

    @JsonIgnore
    @OneToOne(mappedBy = "aluno", cascade = CascadeType.ALL)
    private Anaminese anamnese;

    @JsonIgnore
    @OneToMany(mappedBy = "aluno")
    private List<Sessao> sessoes;

}
