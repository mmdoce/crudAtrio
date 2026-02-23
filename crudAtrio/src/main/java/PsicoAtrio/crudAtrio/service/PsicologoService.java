package PsicoAtrio.crudAtrio.service;

import PsicoAtrio.crudAtrio.entity.Psicologo;
import PsicoAtrio.crudAtrio.repository.PsicologoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PsicologoService {

    private final PsicologoRepository repository;

    public PsicologoService(PsicologoRepository repository){
        this.repository = repository;
    }

    public Psicologo criar(Psicologo psicologo){
        return repository.save(psicologo);
    }

    public List<Psicologo> listar(){
        return repository.findAll();
    }

    public Psicologo buscarPorId(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Psicologo não encontrado"));
    }

    public void deletar(Long id){
        repository.deleteById(id);
    }
}
