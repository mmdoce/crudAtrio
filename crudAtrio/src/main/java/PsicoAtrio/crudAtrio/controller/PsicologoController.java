package PsicoAtrio.crudAtrio.controller;

import PsicoAtrio.crudAtrio.entity.Psicologo;
import PsicoAtrio.crudAtrio.service.PsicologoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/psicologos")
@CrossOrigin("*")
public class PsicologoController {

    private final PsicologoService service;

    public PsicologoController(PsicologoService service){
        this.service = service;
    }

    @PostMapping
    public Psicologo criar(@RequestBody Psicologo psicologo){
        return service.criar(psicologo);
    }

    @GetMapping
    public List<Psicologo> listar(){
        return service.listar();
    }

    @GetMapping("/{id}")
    public Psicologo buscar(@PathVariable Long id){
        return service.buscarPorId(id);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id){
        service.deletar(id);
    }
}