package com.study.hsn.Usuario;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;

import static org.mockito.Mockito.*;


class UsuarioServiceTest {

    @Mock
    private UsuarioDB db;

    @Mock
    private UsuarioMapper mapper;

    @Autowired
    @InjectMocks
    private UsuarioService userservice;

    @BeforeEach
    void setup(){
        MockitoAnnotations.initMocks(this);
    }


    @Test
    @DisplayName("should create user")
    void creatAccountCase1() {

        when(mapper.map(new UsuarioDTO())).thenReturn(new Usuario());
        when(mapper.map(new Usuario())).thenReturn(new UsuarioDTO());

        UsuarioDTO dto = new UsuarioDTO(1L, "hudson", "email", "999111", "123" );
        userservice.creatAccount(dto);

        verify(db, times(1)).save(any());

    }

    @Test
    void listUsers() {
    }

    @Test
    void deleteUserById() {
    }

    @Test
    void findById() {
    }

    @Test
    void atualizar() {
    }
}