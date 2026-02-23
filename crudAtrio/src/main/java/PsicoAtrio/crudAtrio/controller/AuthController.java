package PsicoAtrio.crudAtrio.controller;

import PsicoAtrio.crudAtrio.DTO.LoginRequest;
import PsicoAtrio.crudAtrio.entity.Usuario;
import PsicoAtrio.crudAtrio.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UsuarioRepository usuarioRepository;


    @PostMapping("/login")
    public Object login(@RequestBody LoginRequest request) {

        Optional<Usuario> usuario = usuarioRepository.findByEmail(request.getEmail());

        if (usuario.isEmpty()) {

            return "Usuário não encontrado";
        }

        if (!usuario.get().getSenha().equals(request.getSenha())) {
            return "Senha incorreta";
        }

        return usuario.get();
    }

    @PostMapping("/register")
    public Usuario register(@RequestBody Usuario usuario) {
        return usuarioRepository.save(usuario);
    }
}