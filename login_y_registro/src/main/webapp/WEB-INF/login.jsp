<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8"/>
        <title>Registrarse</title>
        <link rel="stylesheet" href="/css/styles.css" />
    </head>
    <body>
        <h1>Registro y login</h1>
        
        <div class="contenedor-horizontal">
        <div>
        <form:form action="/procesa/registro" method="POST" modelAttribute="usuario">
            <h2>Registro</h2>
            <form:label path="username">Nombre de Usuario:</form:label>
            <form:input path="username" type="text" />
            <form:errors path="username" class="error" />

            <form:label path="password">Contraseña:</form:label>
            <form:input path="password" type="password" />
            <form:errors path="password" class="error" />

            <form:label path="confirmarPassword">Confirmar Contraseña:</form:label>
            <form:input path="confirmarPassword" type="password" />
            <form:errors path="confirmarPassword" class="error" />

            <form:label path="nombre">Nombre:</form:label>
            <form:input path="nombre" type="text" />
            <form:errors path="nombre" class="error" />

            <form:label path="apellido">Apellido:</form:label>
            <form:input path="apellido" type="text" />
            <form:errors path="apellido" class="error" />

            <form:label path="email">Correo Electrónico:</form:label>
            <form:input path="email" type="text" />
            <form:errors path="email" class="error" />

            <form:label path="fechaNacimiento">Fecha de nacimiento:</form:label>
            <form:input path="fechaNacimiento" type="date" />
            <form:errors path="fechaNacimiento" class="error" />
            <input type="submit" value="Registrarse" />
        </form:form>
        </div>

        <div>
        <form:form action="/procesa/login" method="POST" modelAttribute="loginUsuario">
                    <h2>Iniciar Sesión</h2>

                    <form:label path="email">Correo Electrónico:</form:label>
                    <form:input type="text" path="email"/>
                    <form:errors path="email"/>

                    <form:label path="password">Contraseña:</form:label>
                    <form:input path="password" type="password" />
                    <form:errors path="password" class="error" />

                    <input type="submit" value="Iniciar Sesión">
                </form:form>
            </div>
        </div>
    </body>
</html>