package PsicoAtrio.crudAtrio.repository;

import PsicoAtrio.crudAtrio.entity.Sessao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SessaoRepository extends JpaRepository<Sessao, Long> {


    Optional<Sessao> findTopByAlunoAlunoIdOrderByDataSessaoDesc(Long alunoId);

    List<Sessao> findByAlunoAlunoIdOrderByDataSessaoDesc(Long alunoId);

}