package com.study.hsn;


import com.study.hsn.Usuario.UsuarioDB;
import com.study.hsn.Usuario.UsuarioDTO;
import com.study.hsn.Usuario.UsuarioService;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class Controller {

    private final UsuarioService service;


    public Controller(UsuarioService service) {
        this.service = service;
    }

    @GetMapping(value = "/listar")
    public List<UsuarioDTO> listarUsuarios(){
        return service.listUsers();
    }

    @GetMapping(value = "/listarum")
    public UsuarioDTO listarUsuariosUm(){
        return new UsuarioDTO();
    }
/*
    @PostAuthorize("returnObject.nome")
    @PostMapping(value = "/criar")

    public UsuarioDTO criarUser(@RequestBody UsuarioDTO userDTO){

        return service.creatAccount(userDTO);
    }
    */

}
