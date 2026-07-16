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
@Table(name = "usuario", schema = "public")
public class Usuario {
    @NotNull
    @Id
    @Column(name = "id_Usuario", nullable = false)
    private Short idUsuario;

    @Size(max = 50)
    @NotNull
    @Column(name = "nombre", nullable = false, length = 50)
    private String nombre;

    @Size(max = 255)
    @NotNull
    @Column(name = "contrasenia", nullable = false)
    private String contrasenia;


}