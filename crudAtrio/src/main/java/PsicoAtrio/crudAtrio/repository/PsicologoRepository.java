package PsicoAtrio.crudAtrio.repository;

import PsicoAtrio.crudAtrio.entity.Psicologo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PsicologoRepository extends JpaRepository<Psicologo, Long> {
}