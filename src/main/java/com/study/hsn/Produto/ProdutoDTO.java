package com.study.hsn.Produto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProdutoDTO {


    private Long id;
    private String nome;
    private Double preco;
    private String imgUrl;
    private String descricao;




}
