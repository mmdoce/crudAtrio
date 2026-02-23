package PsicoAtrio.crudAtrio.service;

import PsicoAtrio.crudAtrio.entity.Aluno;
import PsicoAtrio.crudAtrio.entity.Anaminese;
import PsicoAtrio.crudAtrio.repository.AlunoRepository;
import PsicoAtrio.crudAtrio.repository.AnamineseRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class AnamineseService {

    private final AnamineseRepository anamineseRepository;
    private final AlunoRepository alunoRepository;

    public AnamineseService(AnamineseRepository anamineseRepository,
                            AlunoRepository alunoRepository) {
        this.anamineseRepository = anamineseRepository;
        this.alunoRepository = alunoRepository;
    }

    // ✅ Criar anamnese (uma por aluno)
    public Anaminese criarAnaminese(Long alunoId, Anaminese anamnese) {

        Aluno aluno = alunoRepository.findById(alunoId)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado"));

        // ❗ impedir duplicação
        if (anamineseRepository.findByAlunoAlunoId(alunoId).isPresent()) {
            throw new RuntimeException("Aluno já possui anamnese");
        }

        anamnese.setAluno(aluno);

        if (anamnese.getDataSessao() == null) {
            anamnese.setDataSessao(LocalDate.now());
        }

        return anamineseRepository.save(anamnese);
    }

    // ✅ Buscar anamnese (pode retornar null se não existir)
    public Anaminese buscarPorAluno(Long alunoId) {
        return anamineseRepository
                .findByAlunoAlunoId(alunoId)
                .orElse(null);
    }
}