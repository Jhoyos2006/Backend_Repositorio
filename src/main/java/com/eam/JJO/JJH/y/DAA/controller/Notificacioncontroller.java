package com.eam.JJO.JJH.y.DAA.controller;

import com.eam.JJO.JJH.y.DAA.dto.NotificacionDto;
import com.eam.JJO.JJH.y.DAA.service.NotificacionService;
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
@RequestMapping("/api/v1/notifications")
@Tag(name = "Notificaciones", description = "Operaciones de gestión de notificaciones: creación, consulta y estado")
public class Notificacioncontroller {

    @Autowired
    private NotificacionService notificacionService;

    @Operation(summary = "Crear una nueva notificación", description = "Registra una nueva notificación en el sistema.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Notificación creada exitosamente",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = NotificacionDto.class))),
            @ApiResponse(responseCode = "400", description = "Datos inválidos o destinatario no válido",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = String.class)))
    })
    @PostMapping
    public ResponseEntity<NotificacionDto> createNotification(@RequestBody NotificacionDto notificacionDto) {
        NotificacionDto created = notificacionService.createNotification(notificacionDto);
        return ResponseEntity.status(201).body(created);
    }

    @Operation(summary = "Obtener todas las notificaciones", description = "Retorna la lista completa de notificaciones registradas.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de notificaciones obtenida exitosamente",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = NotificacionDto.class))),
            @ApiResponse(responseCode = "204", description = "No hay notificaciones registradas",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = String.class)))
    })
    @GetMapping
    public ResponseEntity<List<NotificacionDto>> getAllNotifications() {
        List<NotificacionDto> notifications = notificacionService.getAllNotifications();
        return notifications.isEmpty() ?
                ResponseEntity.noContent().build() :
                ResponseEntity.ok(notifications);
    }

    @Operation(summary = "Obtener una notificación por ID", description = "Retorna los detalles de una notificación específica por su identificador único.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Notificación encontrada",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = NotificacionDto.class))),
            @ApiResponse(responseCode = "404", description = "Notificación no encontrada",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = String.class)))
    })
    @GetMapping("/{id}")
    public ResponseEntity<NotificacionDto> getNotificationById(@PathVariable Long id) {
        NotificacionDto notificacion = notificacionService.getNotificationById(id);
        return ResponseEntity.ok(notificacion);
    }

    @Operation(summary = "Actualizar una notificación", description = "Actualiza los datos de una notificación existente.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Notificación actualizada exitosamente",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = NotificacionDto.class))),
            @ApiResponse(responseCode = "404", description = "Notificación no encontrada",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = String.class)))
    })
    @PutMapping("/{id}")
    public ResponseEntity<NotificacionDto> updateNotification(
            @PathVariable Long id,
            @RequestBody NotificacionDto notificacionDto) {
        NotificacionDto updated = notificacionService.updateNotification(id, notificacionDto);
        return ResponseEntity.ok(updated);
    }

    @Operation(summary = "Eliminar una notificación", description = "Marca una notificación como eliminada (soft delete).")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Notificación eliminada exitosamente"),
            @ApiResponse(responseCode = "404", description = "Notificación no encontrada")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNotification(@PathVariable Long id) {
        notificacionService.deleteNotification(id);
        return ResponseEntity.noContent().build();
    }
}