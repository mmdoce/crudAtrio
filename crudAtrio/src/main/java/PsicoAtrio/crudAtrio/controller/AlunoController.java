package PsicoAtrio.crudAtrio.controller;

import PsicoAtrio.crudAtrio.DTO.FichaAlunoDTO;
import PsicoAtrio.crudAtrio.entity.Aluno;
import PsicoAtrio.crudAtrio.entity.PerfilAlunoDTO;
import PsicoAtrio.crudAtrio.service.AlunoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/alunos")
@CrossOrigin(origins = "*")
public class AlunoController {

    private final AlunoService alunoService;

    public AlunoController(AlunoService alunoService) {
        this.alunoService = alunoService;
    }

    @PostMapping
    public Aluno criarAluno(@RequestBody Aluno aluno) {
        return alunoService.criarAluno(aluno);
    }

    @GetMapping
    public List<Aluno> listarAlunos(){
        return alunoService.listarAlunos();
    }

    @GetMapping("/{id}")
    public Aluno buscarAluno(@PathVariable Long id){
        return alunoService.buscarAlunoPorId(id);
    }

    @PutMapping("/{id}")
    public Aluno atualizarAluno(@PathVariable Long id,
                                @RequestBody Aluno aluno){
        return alunoService.atualizarAluno(id, aluno);
    }

    @DeleteMapping("/{id}")
    public void deletarAluno(@PathVariable Long id){
        alunoService.deletarAluno(id);
    }

    @GetMapping("/{id}/perfil")
    public PerfilAlunoDTO perfil(@PathVariable Long id){
        return alunoService.buscarPerfilAluno(id);
    }

    @GetMapping("/{id}/ficha")
    public FichaAlunoDTO fichaAluno(@PathVariable Long id){
        return alunoService.buscarFichaAluno(id);
    }

}