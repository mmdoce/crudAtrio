package PsicoAtrio.crudAtrio.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "tb_sessoes")
public class Sessao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dataSessao;

    private LocalDate dataProximaSessao;

    @Lob
    private String atendimentoPsicologico;

    @Lob
    private String evolucaoVinculoFamiliar;

    @Lob
    private String atividadesLaborterapicas;

    @Lob
    private String acompanhamentoMedico;

    @Lob
    private String acompanhamentoEspiritual;

    @Lob
    private String possiveisQueixas;

    /* ===== RELACIONAMENTO ALUNO ===== */

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "alunoId")
    private Aluno aluno;

    /* ===== RELACIONAMENTO PSICOLOGO ===== */

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "psicologo_id")
    private Psicologo psicologo;

    @ManyToOne
    @JoinColumn(name = "historico_id")
    private HistoricoTratamento historicoTratamento;




}