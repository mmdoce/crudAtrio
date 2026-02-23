package PsicoAtrio.crudAtrio.repository;

import PsicoAtrio.crudAtrio.entity.Anaminese;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface AnamineseRepository extends JpaRepository<Anaminese, Long> {

    Optional<Anaminese> findByAlunoAlunoId(Long alunoId);

}