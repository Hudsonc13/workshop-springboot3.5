package com.study.hsn.Pedido;


import org.springframework.stereotype.Component;

@Component
public class PedidoMapper {

    public Pedido map(PedidoDTO dto){
        Pedido p = new Pedido();
        p.setId(dto.getId());
        p.setItens(dto.getItens());
        p.setMomento(dto.getMomento());
        p.setPedidoStatus(dto.getPedidoStatus());
        p.setUsuarioFK(dto.getUsuarioFK());
        return p;
    }

    public PedidoDTO map(Pedido p){
        PedidoDTO dto = new PedidoDTO();
        dto.setId(p.getId());
        dto.setItens(p.getItens());
        dto.setMomento(p.getMomento());
        dto.setPedidoStatus(p.getPedidoStatus());
        dto.setUsuarioFK(p.getUsuarioFK());
        return dto;
    }


}
