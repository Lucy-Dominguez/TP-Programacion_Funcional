package org.example.Entidades;

import lombok.*;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Producto {
    private String nombre;
    private String categoria;
    private double precio;
    private int stock;
}
