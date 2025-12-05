package com.study.hsn.Usuario;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface UsuarioDB extends JpaRepository<Usuario, Long> {
}
