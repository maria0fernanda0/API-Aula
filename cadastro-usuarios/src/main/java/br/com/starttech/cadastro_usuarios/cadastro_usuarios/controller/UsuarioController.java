package br.com.starttech.cadastro_usuarios.cadastro_usuarios.controller;


import br.com.starttech.cadastro_usuarios.cadastro_usuarios.repository.UsuarioRepository;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/usuarios")


public class UsuarioController {


    @Autowired
    private UsuarioRepository repository;

    @GetMapping
    public List<Usuario> pegaUsuarios(){
        return repository.findAll();
    }

    @PostMapping
    public void salvaUsuario(@RequestBody Usuario /*classe usuario*/ usuarios /*tabela usuarios*/){

        repository.save(usuario);
    }

}


