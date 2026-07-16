package com.dulcearte.dulceartewebapp.entity;

@lombok.Getter
@lombok.Setter@jakarta.persistence.Entity
@jakarta.persistence.Table(name = "usuario", schema = "public")
public class Usuario {
@jakarta.validation.constraints.NotNull
@jakarta.persistence.Column(name = "\"id_Usuario\"", nullable = false)
private java.lang.Short idUsuario;

@jakarta.validation.constraints.Size(max = 50)
@jakarta.validation.constraints.NotNull
@jakarta.persistence.Column(name = "nombre", nullable = false, length = 50)
private java.lang.String nombre;

@jakarta.validation.constraints.Size(max = 255)
@jakarta.validation.constraints.NotNull
@jakarta.persistence.Column(name = "contrasenia", nullable = false)
private java.lang.String contrasenia;



}