package PsicoAtrio.crudAtrio.controller;

import PsicoAtrio.crudAtrio.entity.Anaminese;
import PsicoAtrio.crudAtrio.service.AnamineseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/anamnese")
@CrossOrigin(origins = "*")
public class AnamineseController {

    private final AnamineseService anamineseService;

    public AnamineseController(AnamineseService anamineseService){
        this.anamineseService = anamineseService;
    }

    // ✅ Criar anamnese
    @PostMapping("/{alunoId}")
    public Anaminese criar(@PathVariable Long alunoId,
                           @RequestBody Anaminese anamnese) {
        return anamineseService.criarAnaminese(alunoId, anamnese);
    }

    // ✅ Buscar anamnese do aluno
    @GetMapping("/aluno/{alunoId}")
    public ResponseEntity<?> buscarAnamnese(@PathVariable Long alunoId){

        return ResponseEntity.ok(
                anamineseService.buscarPorAluno(alunoId)
        );
    }
}