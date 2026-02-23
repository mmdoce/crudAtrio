package PsicoAtrio.crudAtrio.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "tb_anaminese")
public class Anaminese {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dataSessao;

    private Integer numeroSessao;

    private String diaSemana;

    private String horario;

    private String sala;

    @Lob
    private String queixaInicial;

    @Lob
    private String descricaoSessao;

    @Lob
    private String analiseSessao;

    private String crpPsicologo;
    private String nomePsicologo;

    @JsonIgnore
    @OneToOne
    @JoinColumn(name = "aluno_id")
    private Aluno aluno;


}