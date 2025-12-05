package com.study.hsn.Usuario;


import org.springframework.stereotype.Component;

@Component
public class UsuarioMapper {

    public Usuario map(UsuarioDTO dto){
        Usuario user = new Usuario(null, "Maria Brown", "maria@gmail.com", "988888888", "123456");

        user.setId(dto.getId());
        user.setNome(dto.getNome());
        user.setEmail(dto.getEmail());
        user.setPhone(dto.getPhone());
        user.setSenha(dto.getSenha());

        return user;
    }

    public UsuarioDTO map(Usuario user){
        UsuarioDTO dto = new UsuarioDTO();

        dto.setId(user.getId());
        dto.setNome(user.getNome());
        dto.setEmail(user.getEmail());
        dto.setPhone(user.getPhone());
        dto.setSenha(user.getSenha());

        return dto;
    }

}
