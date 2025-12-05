package com.study.hsn.Pedido;

import com.study.hsn.ItemPedido.ItemPedido;
import com.study.hsn.Usuario.Usuario;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class PedidoDTO {


    private Long id;
    private Instant momento;
    private Usuario usuarioFK;
    private Integer pedidoStatus;
    private Set<ItemPedido> itens = new HashSet<>();




}
