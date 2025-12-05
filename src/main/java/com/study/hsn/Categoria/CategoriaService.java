package com.study.hsn.Categoria;


import org.springframework.dao.InvalidDataAccessResourceUsageException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaDB db;

    public CategoriaService(CategoriaDB db) {
        this.db = db;

    }

    public Categoria creat(Categoria c){
        return db.save(c);
    }

    public List<Categoria> list(){
        return db.findAll();
    }

    public void deleteById(Long id){
        if(db.findById(id).isPresent()){
            db.deleteById(id);
        }
        else{
            throw new InvalidDataAccessResourceUsageException("Categoria não encontrado!");
        }
    }




}
