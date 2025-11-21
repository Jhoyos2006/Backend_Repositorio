package com.eam.JJO.JJH.y.DAA.controller;

import com.eam.JJO.JJH.y.DAA.dto.PagoDto;
import com.eam.JJO.JJH.y.DAA.service.PagoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/pagos")  // Cambiado a plural y coherente
@Tag(name = "Pagos", description = "Operaciones de gestión de pagos: creación, consulta y estado")
public class Pagocontroller {

    @Autowired
    private PagoService pagoService;

    @Operation(summary = "Crear un nuevo pago", description = "Registra un nuevo pago asociado a una reserva.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Pago creado exitosamente",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = PagoDto.class))),
            @ApiResponse(responseCode = "400", description = "Datos inválidos o usuario no encontrado",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = String.class)))
    })
    @PostMapping
    public ResponseEntity<PagoDto> createPayment(@RequestBody PagoDto pagoDto) {
        PagoDto created = pagoService.createPago(pagoDto);
        return ResponseEntity.status(201).body(created);
    }

    @Operation(summary = "Obtener todos los pagos", description = "Retorna la lista completa de pagos registrados.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de pagos obtenida exitosamente",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = PagoDto.class))),
            @ApiResponse(responseCode = "204", description = "No hay pagos registrados",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = String.class)))
    })
    @GetMapping
    public ResponseEntity<List<PagoDto>> getAllPayments() {
        List<PagoDto> pagos = pagoService.getAllPagos();
        return pagos.isEmpty() ?
                ResponseEntity.noContent().build() :
                ResponseEntity.ok(pagos);
    }

    @Operation(summary = "Obtener un pago por ID", description = "Retorna los detalles de un pago específico por su identificador único.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Pago encontrado",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = PagoDto.class))),
            @ApiResponse(responseCode = "404", description = "Pago no encontrado",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = String.class)))
    })
    @GetMapping("/{id}")
    public ResponseEntity<PagoDto> getPaymentById(@PathVariable Long id) {
        PagoDto pago = pagoService.getPagoById(id);
        return ResponseEntity.ok(pago);
    }

    @Operation(summary = "Actualizar un pago", description = "Actualiza los datos de un pago existente (solo estado o referencia).")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Pago actualizado exitosamente",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = PagoDto.class))),
            @ApiResponse(responseCode = "404", description = "Pago no encontrado",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = String.class)))
    })
    @PutMapping("/{id}")
    public ResponseEntity<PagoDto> updatePayment(
            @PathVariable Long id,
            @RequestBody PagoDto pagoDto) {
        PagoDto updated = pagoService.updatePago(id, pagoDto);
        return ResponseEntity.ok(updated);
    }

    @Operation(summary = "Eliminar un pago", description = "Marca un pago como eliminado (soft delete).")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Pago eliminado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Pago no encontrado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePayment(@PathVariable Long id) {
        pagoService.deletePago(id);
        return ResponseEntity.noContent().build();
    }
}