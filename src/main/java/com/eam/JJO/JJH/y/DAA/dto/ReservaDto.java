package com.eam.JJO.JJH.y.DAA.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReservaDto {
    private Long id;
    private Long idUsuario;
    private Long idEspacio;
    private String fechaInicio;
    private String fechaFin;
    private String estado;
    private String motivo;
    private String createdAt;
}