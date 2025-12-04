package com.example.login_y_registro.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;


import com.example.login_y_registro.models.LoginUsuario;
import com.example.login_y_registro.models.Usuario;
import com.example.login_y_registro.services.ServicioUsuario;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;


@Controller
public class ControladorUsuarios {
    
    @Autowired
    private ServicioUsuario servicioUsuarios;

    @GetMapping("/")
    public String inicio(HttpSession session, Model modelo) {
        session.invalidate();
        modelo.addAttribute("usuario", new Usuario());
        modelo.addAttribute("loginUsuario", new LoginUsuario());
        return "login.jsp";
    }

    //Procesa registro
    @PostMapping("/procesa/registro")
    public String register(@Valid @ModelAttribute("usuario") Usuario usuarioRegistro,
            BindingResult validaciones,
            HttpSession session, Model modelo) {
        Usuario usuario = this.servicioUsuarios.obtenerUsuarioPorEmail(usuarioRegistro.getEmail());
        if (usuario == null) {
            validaciones = this.servicioUsuarios.validarRegistro(validaciones, usuarioRegistro);
            if (validaciones.hasErrors()) {
                modelo.addAttribute("loginUsuario", new LoginUsuario());
                return "login.jsp";
            }
            usuario = this.servicioUsuarios.crearUsuario(usuarioRegistro);
        }
        usuario.setPassword("");
        session.setAttribute("usuario", usuario);
        return "redirect:/inicio";
    }

// Procesar Login
    @PostMapping("/procesa/login")
    public String login(@Valid @ModelAttribute("loginUsuario") LoginUsuario loginUsuario, BindingResult validaciones, HttpSession session, Model modelo) {
    Usuario usuario = this.servicioUsuarios.obtenerUsuarioPorEmail(loginUsuario.getEmail());
    if (usuario == null) {
        modelo.addAttribute("errorCorreo", "El correo ingresado no existe");
        modelo.addAttribute("usuario", new Usuario());
        return "login.jsp";
    }
    validaciones = this.servicioUsuarios.validarCorreoYPassword(validaciones, loginUsuario);
    if (validaciones.hasErrors()) {
        modelo.addAttribute("usuario", new Usuario());
        return "login.jsp";
    }
    session.setAttribute("idUsuario", usuario.getId());

    return "inicio.jsp";
    }

    //Usuario login entre a pagina de inicio
    @GetMapping("/inicio")
    public String mostrarInicio(HttpSession session, Model modelo) {
    Long idUsuario = (Long) session.getAttribute("idUsuario");
    if (idUsuario == null) {
        return "redirect:/login";
    }
    return "inicio.jsp";
    }

}
