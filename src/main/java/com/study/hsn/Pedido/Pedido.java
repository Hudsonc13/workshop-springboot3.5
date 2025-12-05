package com.study.hsn.Pedido;


import com.study.hsn.ItemPedido.ItemPedido;
import com.study.hsn.Pagamento.Pagamento;
import com.study.hsn.Usuario.Usuario;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Table(name = "pedido")
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    private Instant momento;
    private Integer pedidoStatus;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuarioFK;

    @OneToMany(mappedBy = "id.pedido")
    private Set<ItemPedido> itens = new HashSet<>();

    @OneToOne(mappedBy = "pedido", cascade = CascadeType.ALL)
    private Pagamento pagamento;

    public Pedido(Long id, Instant momento, Usuario user) {
        this.id = id;
        this.momento = momento;
        this.usuarioFK = user;
    }

    public Double total(List<ItemPedido> itens){
        Double total = 0.0;
        for(ItemPedido e : itens){
            total+= e.subTotal(e.getQuantidade(), e.getPreco());
        }
        return total;
    }

    public PedidoStatus getPedidoStatus(Integer code){
        return PedidoStatus.ValueOf(code);
    }


    public void setPedidoStatus(Integer status){
        if(status != null) {
            pedidoStatus = status;
        }
    }



}
