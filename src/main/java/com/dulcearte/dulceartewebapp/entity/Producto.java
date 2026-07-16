package com.dulcearte.dulceartewebapp.entity;

@lombok.Getter
@lombok.Setter@jakarta.persistence.Entity
@jakarta.persistence.Table(name = "producto", schema = "public")
public class Producto {
@jakarta.validation.constraints.NotNull
@jakarta.persistence.Column(name = "\"id_Producto\"", nullable = false)
private java.lang.Short idProducto;

@jakarta.validation.constraints.Size(max = 50)
@jakarta.validation.constraints.NotNull
@jakarta.persistence.Column(name = "nombre", nullable = false, length = 50)
private java.lang.String nombre;

@jakarta.validation.constraints.NotNull
@jakarta.persistence.Column(name = "precio", nullable = false, precision = 10, scale = 2)
private java.math.BigDecimal precio;

@jakarta.validation.constraints.Size(max = 50)
@jakarta.validation.constraints.NotNull
@jakarta.persistence.Column(name = "tamanio", nullable = false, length = 50)
private java.lang.String tamanio;

@jakarta.validation.constraints.Size(max = 100)
@jakarta.validation.constraints.NotNull
@jakarta.persistence.Column(name = "descripcion", nullable = false, length = 100)
private java.lang.String descripcion;

@jakarta.validation.constraints.Size(max = 255)
@jakarta.persistence.Column(name = "imagen")
private java.lang.String imagen;



}