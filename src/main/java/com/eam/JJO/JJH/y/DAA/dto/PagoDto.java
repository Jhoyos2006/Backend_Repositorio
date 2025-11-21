package com.eam.JJO.JJH.y.DAA.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PagoDto {
    private Long id;
    private BigDecimal monto;
    private String metodoPago;
    private String referencia;
    private String estado;
    private String fechaPago;
    private Long idReserva;
}