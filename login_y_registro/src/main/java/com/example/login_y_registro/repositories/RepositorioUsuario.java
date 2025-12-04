package com.example.login_y_registro.repositories;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.login_y_registro.models.Usuario;


@Repository
public interface  RepositorioUsuario extends CrudRepository <Usuario, Long> {
    
    Optional<Usuario> findByEmail(String email);
    
}
