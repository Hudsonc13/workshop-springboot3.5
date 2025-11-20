package com.study.hsn.Usuario;


import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioDTO {

    private UUID id;
    private String nome;
    private String email;
    private String phone;
    private String senha;


}
