package PsicoAtrio.crudAtrio.repository;

import PsicoAtrio.crudAtrio.entity.HistoricoTratamento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface HistoricoTratamentoRepository
        extends JpaRepository<HistoricoTratamento, Long> {

    Optional<HistoricoTratamento> findByAlunoAlunoIdAndDataSaidaIsNull(Long alunoId);
}