package com.study.hsn.Produto;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.study.hsn.Categoria.Categoria;
import com.study.hsn.ItemPedido.ItemPedido;
import com.study.hsn.Pedido.Pedido;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Data
@Table(name = "Produtos")
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private Double preco;
    private String imgUrl;
    private String descricao;

    @OneToMany(mappedBy = "id.produto")
    private Set<ItemPedido> itens = new HashSet<>();

    @JsonIgnore
    @ManyToMany
    @JoinTable(name = "tb_product_categories", //vai criar uma nova tabela somente com os relacionamentos apresentados abaixo.
            joinColumns = @JoinColumn(name = "produto_id"),//colocar essa relação dentro das tabelas ja existentes não seria mais eficiente?
            inverseJoinColumns = @JoinColumn(name = "categoria_id"))
    private Set<Categoria> categories = new HashSet<>();

    public Produto(Long id, String nome, String descricao, double valor, String imgUrl) {
        this.nome = nome;
        this.preco = valor;
        this.imgUrl = imgUrl;
        this.descricao = descricao;
    }

    @JsonIgnore
    public Set<Pedido> getPedidos(){
        Set<Pedido> p = new HashSet<>();
        for(ItemPedido i : itens){
            p.add(i.getPedido());
        }
        return p;
    }


    public Double getPrice() {
        return preco;
    }
}
