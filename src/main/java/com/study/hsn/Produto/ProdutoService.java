package com.study.hsn.Produto;


import org.springframework.dao.InvalidDataAccessResourceUsageException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProdutoService {

    private final ProdutoDB db;
    private final ProdutoMapper mapper;

    public ProdutoService(ProdutoDB db, ProdutoMapper mapper) {
        this.db = db;
        this.mapper = mapper;
    }

    public ProdutoDTO creat(ProdutoDTO dto){
        Produto user = mapper.map(dto);
        db.save(user);
        return mapper.map(user);
    }

    public List<ProdutoDTO> listAll(){

        List<Produto> users = db.findAll();
        return users
                .stream()
                .map(mapper::map)
                .collect(Collectors.toList());
    }

    public void deleteById(Long id){
        if(db.findById(id).isPresent()){
            db.deleteById(id);
        }
        else{
            throw new InvalidDataAccessResourceUsageException("Produto não encontrado!");
        }
    }




}
