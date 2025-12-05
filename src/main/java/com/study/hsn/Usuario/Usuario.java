package com.study.hsn.Usuario;


import com.study.hsn.Pedido.Pedido;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.util.ArrayList;
import java.util.List;
import java.util.UUID;


@Table(name = "Usuarios")
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Usuario{

    @Column(name = "ID")
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "nome")
    private String nome;
    @Column(name = "email")
    private String email;
    @Column(name = "phone")
    private String phone;
    @Column(name = "senha")
    private String senha;

    @OneToMany(mappedBy = "usuarioFK")
    private List<Pedido> pedidos = new ArrayList<>();

    public Usuario(UUID id, String nome, String mail, String number, String senha) {
        this.nome = nome;
        this.email = mail;
        this.phone = number;
        this.senha = senha;
    }
}
