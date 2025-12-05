package com.study.hsn.Pedido;


import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class PedidoService {

    private final PedidoMapper mapper;
    private final PedidoDB db;

    public PedidoService(PedidoDB db, PedidoMapper mapper) {
        this.db = db;
        this.mapper = mapper;
    }

    public PedidoDTO criarPedido(PedidoDTO dto){
        Pedido p = mapper.map(dto);
        p.setMomento(Instant.now());
        db.save(p);
        return mapper.map(p);
    }



}
