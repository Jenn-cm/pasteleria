package com.dulcearte.dulceartewebapp.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "pedido", schema = "public")
public class Pedido {
    @NotNull
    @Id
    @Column(name = "id_Pedido", nullable = false)
    private Short idPedido;

    @NotNull
    @Column(name = "id_Producto", nullable = false)
    private Short idProducto;

    @NotNull
    @Column(name = "id_Cliente", nullable = false)
    private Short idCliente;

    @NotNull
    @Column(name = "fecha_Pedido", nullable = false)
    private LocalDate fechaPedido;

    @NotNull
    @Column(name = "fecha_Entrega", nullable = false)
    private LocalDate fechaEntrega;

    @NotNull
    @Column(name = "cantidad", nullable = false)
    private Short cantidad;

    @Column(name = "estado", columnDefinition = "varchar [](20) not null")
    private Object estado;

    @NotNull
    @Column(name = "notas", nullable = false, length = Integer.MAX_VALUE)
    private String notas;


}