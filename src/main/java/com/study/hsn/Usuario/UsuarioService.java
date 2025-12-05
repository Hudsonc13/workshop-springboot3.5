package com.study.hsn.Usuario;


import com.study.hsn.Exceptions.DatabaseException;
import com.study.hsn.Exceptions.ResourceNotFoundException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.dao.InvalidDataAccessResourceUsageException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class UsuarioService {

    private final UsuarioDB db;
    private final UsuarioMapper mapper;

    public UsuarioService(UsuarioDB db, UsuarioMapper mapper) {
        this.db = db;
        this.mapper = mapper;
    }

    public UsuarioDTO creatAccount(UsuarioDTO dto){
        Usuario user = mapper.map(dto);
        db.save(user);
        return mapper.map(user);
    }

    public List<UsuarioDTO> listUsers(){

        List<Usuario> users = db.findAll();
        return users
                .stream()
                .map(mapper::map)
                .collect(Collectors.toList());
    }

    public void deleteUserById(Long id){
        try{
            db.deleteById(id);
        } catch (EmptyResultDataAccessException e){
            throw new ResourceNotFoundException(id);
        } catch (DataIntegrityViolationException e){
            throw new DatabaseException(e.getMessage());
        }
    }

    public UsuarioDTO findById(Long id){
        Optional<Usuario> user = db.findById(id);
        return mapper.map(user.orElseThrow(() -> new ResourceNotFoundException(id)));
    }

    public UsuarioDTO atualizar(Long id,UsuarioDTO dto){
        try{
            Usuario user = mapper.map(dto);
            dto.setId(id);
            db.save(user);
            return mapper.map(user);
        } catch (EntityNotFoundException e){
            throw new ResourceNotFoundException(id);
        }
    }




}
