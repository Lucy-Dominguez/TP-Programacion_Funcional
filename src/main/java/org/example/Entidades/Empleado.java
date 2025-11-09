package org.example.Entidades;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Empleado {
    private  String nombre;
    private String departamento;
    private double salario;
    private int edad;
}
