package org.example.Entidades;

import lombok.*;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Alumno {
    private String nombre;
    private int nota;
    private String curso;
}
