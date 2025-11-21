package com.eam.JJO.JJH.y.DAA.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EspacioDto {
    private Long id;
    private String nombre;
    private String descripcion;
    private String codigo;
    private String status;
    private String createdAt;
}