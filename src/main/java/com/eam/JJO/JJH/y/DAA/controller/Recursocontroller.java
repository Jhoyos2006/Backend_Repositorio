package com.eam.JJO.JJH.y.DAA.controller;

import com.eam.JJO.JJH.y.DAA.dto.RecursoDto;
import com.eam.JJO.JJH.y.DAA.service.RecursoService;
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
@RequestMapping("/api/v1/recursos")
@Tag(name = "Recursos", description = "Gestión de recursos físicos en espacios de co-working")
public class Recursocontroller {

    @Autowired
    private RecursoService recursoService;

    @Operation(summary = "Crear un nuevo recurso", description = "Registra un recurso físico disponible en un espacio.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Recurso creado exitosamente",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = RecursoDto.class))),
            @ApiResponse(responseCode = "400", description = "Datos inválidos",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = String.class)))
    })
    @PostMapping
    public ResponseEntity<RecursoDto> createResource(@RequestBody RecursoDto recursoDto) {
        RecursoDto created = recursoService.createRecurso(recursoDto);
        return ResponseEntity.status(201).body(created);
    }

    @Operation(summary = "Obtener todos los recursos", description = "Lista completa de recursos registrados.")
    @GetMapping
    public ResponseEntity<List<RecursoDto>> getAllResources() {
        List<RecursoDto> resources = recursoService.getAllRecursos();
        return ResponseEntity.ok(resources);
    }

    @Operation(summary = "Obtener recursos por espacio", description = "Filtra recursos por ID del espacio.")
    @GetMapping("/by-space/{idEspacio}")
    public ResponseEntity<List<RecursoDto>> getResourcesBySpace(@PathVariable Long idEspacio) {
        List<RecursoDto> resources = recursoService.getRecursosByEspacio(idEspacio);
        return ResponseEntity.ok(resources);
    }

    @Operation(summary = "Obtener recurso por ID", description = "Retorna los detalles de un recurso específico.")
    @GetMapping("/{id}")
    public ResponseEntity<RecursoDto> getResourceById(@PathVariable Long id) {
        RecursoDto recurso = recursoService.getRecursoById(id);
        return ResponseEntity.ok(recurso);
    }

    @Operation(summary = "Actualizar un recurso", description = "Actualiza los metadatos de un recurso existente.")
    @PutMapping("/{id}")
    public ResponseEntity<RecursoDto> updateResource(
            @PathVariable Long id,
            @RequestBody RecursoDto recursoDto) {
        RecursoDto updated = recursoService.updateRecurso(id, recursoDto);
        return ResponseEntity.ok(updated);
    }

    @Operation(summary = "Cambiar disponibilidad", description = "Marca un recurso como disponible o no disponible (mantenimiento).")
    @PatchMapping("/{id}/availability")
    public ResponseEntity<RecursoDto> updateAvailability(
            @PathVariable Long id,
            @RequestBody Boolean disponible) {
        RecursoDto updated = recursoService.updateAvailability(id, disponible);
        return ResponseEntity.ok(updated);
    }

    @Operation(summary = "Eliminar un recurso", description = "Elimina un recurso del sistema (soft delete).")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteResource(@PathVariable Long id) {
        recursoService.deleteRecurso(id);
        return ResponseEntity.noContent().build();
    }
}