package com.dulcearte.dulceartewebapp.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "cliente", schema = "public")
public class Cliente {
    @NotNull
    @Id
    @Column(name = "id_Cliente", nullable = false)
    private Short idCliente;

    @Size(max = 50)
    @NotNull
    @Column(name = "nombre", nullable = false, length = 50)
    private String nombre;

    @Size(max = 9)
    @NotNull
    @Column(name = "telefono", nullable = false, length = 9)
    private String telefono;

    @Size(max = 254)
    @NotNull
    @Column(name = "correo", nullable = false, length = 254)
    private String correo;


}