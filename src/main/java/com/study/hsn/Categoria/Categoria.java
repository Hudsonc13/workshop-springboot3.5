package com.study.hsn.Categoria;


import com.study.hsn.Produto.Produto;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String categoria;

    @ManyToMany(mappedBy = "categories")
    private Set<Produto> producties = new HashSet<>();


    public Categoria(Long id, String categoria) {
        this.id = id;
        this.categoria = categoria;
    }
}
