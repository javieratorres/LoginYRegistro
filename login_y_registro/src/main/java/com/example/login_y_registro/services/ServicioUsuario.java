package com.example.login_y_registro.services;

import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;

import com.example.login_y_registro.models.LoginUsuario;
import com.example.login_y_registro.models.Usuario;
import com.example.login_y_registro.repositories.RepositorioUsuario;

@Service
public class ServicioUsuario {

    @Autowired
    private RepositorioUsuario repositorioUsuario;

    //CRUD

    //C -> Create (con hash de contraseña)
    public Usuario crearUsuario(Usuario usuario) {
        String hashPassword = BCrypt.hashpw(usuario.getPassword(), BCrypt.gensalt());
        usuario.setPassword(hashPassword);
        return this.repositorioUsuario.save(usuario);
    }
    //R -> Read
    public Usuario obtenerUsuarioPorEmail(String email) {
        return this.repositorioUsuario.findByEmail(email).orElse(null);
    }

    public Usuario obtenerUsuarioPorId(Long id) {
        return this.repositorioUsuario.findById(id).orElse(null);
    }
    
    // Validacion de password
    public BindingResult validarPasswords(BindingResult validaciones, Usuario usuario) {
        if (!usuario.getPassword().equals(usuario.getConfirmarPassword())) {
            validaciones.rejectValue("confirmarPassword", "passwordNoCoincide", "Las contraseñas no coinciden.");
        }
        return validaciones;
    }

    // Validación del email y password
    public BindingResult validarCorreoYPassword(BindingResult validaciones, LoginUsuario loginUsuario) {
        Usuario usuarioDB = this.obtenerUsuarioPorEmail(loginUsuario.getEmail());
        if (usuarioDB == null) {
            validaciones.rejectValue("email", "emailNoRegistrado",
                    "El email ingresado no corresponde a ningún usuario registrado.");
        } else {
            if (!BCrypt.checkpw(loginUsuario.getPassword(), usuarioDB.getPassword())) {
                validaciones.rejectValue("password", "passwordIncorrecta", "Credenciales incorrectas.");
            }
        }
        return validaciones;
    }

    //Validar Registro
    public BindingResult validarRegistro(BindingResult validaciones, Usuario usuario) {
        if (!usuario.getPassword().equals(usuario.getConfirmarPassword())) {
        validaciones.rejectValue("confirmarPassword", "passwordNoCoincide", "Las contraseñas no coinciden.");
    }
        return validaciones;
        }

}