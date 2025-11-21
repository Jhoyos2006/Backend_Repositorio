package com.eam.JJO.JJH.y.DAA.controller;

import com.eam.JJO.JJH.y.DAA.dto.ReservaDto;
import com.eam.JJO.JJH.y.DAA.service.ReservaService;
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
@RequestMapping("/api/v1/reservas")  // Cambiado a plural y coherente
@Tag(name = "Reservas", description = "Gestión de reservas de recursos en espacios de co-working")
public class Reservacontroller {

    @Autowired
    private ReservaService reservaService;

    @Operation(summary = "Crear una nueva reserva", description = "Registra una reserva de un recurso por un usuario en un rango de fechas.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Reserva creada exitosamente",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ReservaDto.class))),
            @ApiResponse(responseCode = "400", description = "Rango de fechas inválido o recurso no disponible",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = String.class)))
    })
    @PostMapping
    public ResponseEntity<ReservaDto> createReservation(@RequestBody ReservaDto reservaDto) {
        ReservaDto created = reservaService.createReserva(reservaDto);
        return ResponseEntity.status(201).body(created);
    }

    @Operation(summary = "Obtener todas las reservas", description = "Retorna la lista completa de reservas registradas.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de reservas obtenida exitosamente",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ReservaDto.class))),
            @ApiResponse(responseCode = "204", description = "No hay reservas registradas",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = String.class)))
    })
    @GetMapping
    public ResponseEntity<List<ReservaDto>> getAllReservations() {
        List<ReservaDto> reservas = reservaService.getAllReservas();
        return reservas.isEmpty() ?
                ResponseEntity.noContent().build() :
                ResponseEntity.ok(reservas);
    }

    @Operation(summary = "Obtener una reserva por ID", description = "Retorna los detalles de una reserva específica por su identificador único.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Reserva encontrada",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ReservaDto.class))),
            @ApiResponse(responseCode = "404", description = "Reserva no encontrada",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = String.class)))
    })
    @GetMapping("/{id}")
    public ResponseEntity<ReservaDto> getReservationById(@PathVariable Long id) {
        ReservaDto reserva = reservaService.getReservaById(id);
        return ResponseEntity.ok(reserva);
    }

    @Operation(summary = "Actualizar una reserva", description = "Actualiza los datos de una reserva existente (fechas, estado, motivo, etc.).")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Reserva actualizada exitosamente",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ReservaDto.class))),
            @ApiResponse(responseCode = "404", description = "Reserva no encontrada",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = String.class)))
    })
    @PutMapping("/{id}")
    public ResponseEntity<ReservaDto> updateReservation(
            @PathVariable Long id,
            @RequestBody ReservaDto reservaDto) {
        ReservaDto updated = reservaService.updateReserva(id, reservaDto);
        return ResponseEntity.ok(updated);
    }

    @Operation(summary = "Cancelar una reserva", description = "Cambia el estado de una reserva a 'CANCELADA'.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Reserva cancelada exitosamente",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ReservaDto.class))),
            @ApiResponse(responseCode = "404", description = "Reserva no encontrada",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = String.class)))
    })
    @PatchMapping("/{id}/cancel")
    public ResponseEntity<ReservaDto> cancelReservation(@PathVariable Long id) {
        ReservaDto cancelled = reservaService.cancelReserva(id);
        return ResponseEntity.ok(cancelled);
    }

    @Operation(summary = "Eliminar una reserva", description = "Marca una reserva como eliminada (soft delete).")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Reserva eliminada exitosamente"),
            @ApiResponse(responseCode = "404", description = "Reserva no encontrada")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReservation(@PathVariable Long id) {
        reservaService.deleteReserva(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Obtener reservas por usuario", description = "Filtra las reservas por el ID del usuario.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de reservas del usuario obtenida exitosamente",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ReservaDto.class))),
            @ApiResponse(responseCode = "404", description = "Usuario no tiene reservas",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = String.class)))
    })
    @GetMapping("/by-user/{idUsuario}")
    public ResponseEntity<List<ReservaDto>> getReservationsByUser(@PathVariable Long idUsuario) {
        List<ReservaDto> reservas = reservaService.getReservasByUser(idUsuario);
        return ResponseEntity.ok(reservas);
    }

    @Operation(summary = "Obtener reservas por recurso", description = "Filtra las reservas por el ID del recurso.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de reservas del recurso obtenida exitosamente",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ReservaDto.class))),
            @ApiResponse(responseCode = "404", description = "Recurso no tiene reservas",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = String.class)))
    })
    @GetMapping("/by-resource/{idRecurso}")
    public ResponseEntity<List<ReservaDto>> getReservationsByResource(@PathVariable Long idRecurso) {
        List<ReservaDto> reservas = reservaService.getReservasByRecurso(idRecurso);
        return ResponseEntity.ok(reservas);
    }
}