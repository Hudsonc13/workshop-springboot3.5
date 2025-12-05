package com.study.hsn.Produto;

import org.springframework.stereotype.Component;

@Component
public class ProdutoMapper {

    public Produto map(ProdutoDTO dto){
        Produto produto = new Produto();

        produto.setId(dto.getId());
        produto.setNome(dto.getNome());
        produto.setPreco(dto.getPreco());
        produto.setImgUrl(dto.getImgUrl());
        produto.setDescricao(dto.getDescricao());

        return produto;
    }

    public ProdutoDTO map(Produto produto){
        ProdutoDTO dto = new ProdutoDTO();

        dto.setId(produto.getId());
        dto.setNome(produto.getNome());
        dto.setPreco(produto.getPreco());
        dto.setImgUrl(produto.getImgUrl());
        dto.setDescricao(produto.getDescricao());

        return dto;
    }

}
