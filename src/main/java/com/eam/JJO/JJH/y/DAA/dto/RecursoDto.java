package com.eam.JJO.JJH.y.DAA.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RecursoDto {
    private Long id;
    private String nombre;
    private String tipo;
    private String estado;
    private String ubicacion;
    private Long idEspacio;
}