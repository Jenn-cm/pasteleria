package com.dulcearte.dulceartewebapp.entity;

@lombok.Getter
@lombok.Setter@jakarta.persistence.Entity
@jakarta.persistence.Table(name = "pedido", schema = "public")
public class Pedido {
@jakarta.validation.constraints.NotNull
@jakarta.persistence.Column(name = "\"id_Pedido\"", nullable = false)
private java.lang.Short idPedido;

@jakarta.validation.constraints.NotNull
@jakarta.persistence.Column(name = "\"id_Producto\"", nullable = false)
private java.lang.Short idProducto;

@jakarta.validation.constraints.NotNull
@jakarta.persistence.Column(name = "\"id_Cliente\"", nullable = false)
private java.lang.Short idCliente;

@jakarta.validation.constraints.NotNull
@jakarta.persistence.Column(name = "\"fecha_Pedido\"", nullable = false)
private java.time.LocalDate fechaPedido;

@jakarta.validation.constraints.NotNull
@jakarta.persistence.Column(name = "\"fecha_Entrega\"", nullable = false)
private java.time.LocalDate fechaEntrega;

@jakarta.validation.constraints.NotNull
@jakarta.persistence.Column(name = "cantidad", nullable = false)
private java.lang.Short cantidad;

@jakarta.persistence.Column(name = "estado", columnDefinition = "varchar [](20) not null")
private java.lang.Object estado;

@jakarta.validation.constraints.NotNull
@jakarta.persistence.Column(name = "notas", nullable = false, length = Integer.MAX_VALUE)
private java.lang.String notas;



}