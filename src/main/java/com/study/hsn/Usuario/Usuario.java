package com.study.hsn.Usuario;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.util.UUID;


@Table(name = "Usuarios")
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Usuario {

    @Column(name = "ID")
    @Id
    @GeneratedValue (strategy = GenerationType.UUID)
    private UUID id;
    @Column(name = "nome")
    private String nome;
    @Column(name = "email")
    private String email;
    @Column(name = "phone")
    private String phone;
    @Column(name = "senha")
    private String senha;


}
