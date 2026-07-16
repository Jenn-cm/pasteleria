package com.dulcearte.dulceartewebapp.entity;

@lombok.Getter
@lombok.Setter@jakarta.persistence.Entity
@jakarta.persistence.Table(name = "cliente", schema = "public")
public class Cliente {
@jakarta.validation.constraints.NotNull
@jakarta.persistence.Column(name = "\"id_Cliente\"", nullable = false)
private java.lang.Short idCliente;

@jakarta.validation.constraints.Size(max = 50)
@jakarta.validation.constraints.NotNull
@jakarta.persistence.Column(name = "nombre", nullable = false, length = 50)
private java.lang.String nombre;

@jakarta.validation.constraints.Size(max = 9)
@jakarta.validation.constraints.NotNull
@jakarta.persistence.Column(name = "telefono", nullable = false, length = 9)
private java.lang.String telefono;

@jakarta.validation.constraints.Size(max = 254)
@jakarta.validation.constraints.NotNull
@jakarta.persistence.Column(name = "correo", nullable = false, length = 254)
private java.lang.String correo;



}