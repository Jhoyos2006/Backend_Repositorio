package com.eam.JJO.JJH.y.DAA.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class NotificacionDto {
    private Long id;
    private String titulo;
    private String contenido;
    private String tipo;
    private String destinatario;
    private String estado;
    private Boolean leida;
    private Long idUsuario;
}