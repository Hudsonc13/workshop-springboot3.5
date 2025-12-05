package com.study.hsn.ItemPedido;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.study.hsn.Pedido.Pedido;
import com.study.hsn.Produto.Produto;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Table(name = "Ordem")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class ItemPedido {

    @EmbeddedId
    private ItemPedidoPK id = new ItemPedidoPK();

    private Integer quantidade;
    private Double preco;

    public ItemPedido(Pedido pedido, Produto produto, int quant, Double price) {
        id.setPedido(pedido);
        id.setProduto(produto);
        this.quantidade = quant;
        this.preco = price;
    }


    public Double subTotal(int quantidade, Double preco){
        return quantidade*preco;
    }

    @JsonIgnore
    public Pedido getPedido(){
        return id.getPedido();
    }

    public void setPedido(Pedido p){
        id.setPedido(p);
    }

    @JsonIgnore
    public Produto getProduto(){
        return id.getProduto();
    }

    public void setProduto(Produto p){
        id.setProduto(p);
    }


}
