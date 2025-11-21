package com.eam.JJO.JJH.y.DAA.controller;

import com.eam.JJO.JJH.y.DAA.dto.EspacioDto;
import com.eam.JJO.JJH.y.DAA.service.EspacioService;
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
@RequestMapping("/api/v1/espacios")  // Cambiado a plural y coherente
@Tag(name = "Espacios", description = "Operaciones de gestión de espacios: creación, consulta y estado")
public class Espaciocontroller {

    @Autowired
    private EspacioService espacioService;

    @Operation(summary = "Crear un nuevo espacio", description = "Registra un nuevo espacio en el sistema.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Espacio creado exitosamente",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = EspacioDto.class))),
            @ApiResponse(responseCode = "400", description = "Código del espacio ya existe",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = String.class)))
    })
    @PostMapping
    public ResponseEntity<EspacioDto> createSpace(@RequestBody EspacioDto espacioDto) {
        EspacioDto created = espacioService.createEspacio(espacioDto);
        return ResponseEntity.status(201).body(created);
    }

    @Operation(summary = "Obtener todos los espacios", description = "Retorna la lista completa de espacios registrados.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de espacios obtenida exitosamente",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = EspacioDto.class))),
            @ApiResponse(responseCode = "204", description = "No hay espacios registrados",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = String.class)))
    })
    @GetMapping
    public ResponseEntity<List<EspacioDto>> getAllSpaces() {
        List<EspacioDto> spaces = espacioService.getAllEspacios();
        return spaces.isEmpty() ?
                ResponseEntity.noContent().build() :
                ResponseEntity.ok(spaces);
    }

    @Operation(summary = "Obtener un espacio por ID", description = "Retorna los detalles de un espacio específico por su identificador único.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Espacio encontrado",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = EspacioDto.class))),
            @ApiResponse(responseCode = "404", description = "Espacio no encontrado",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = String.class)))
    })
    @GetMapping("/{id}")
    public ResponseEntity<EspacioDto> getSpaceById(@PathVariable Long id) {
        EspacioDto espacio = espacioService.getEspacioById(id);
        return ResponseEntity.ok(espacio);
    }

    @Operation(summary = "Actualizar un espacio", description = "Actualiza los datos de un espacio existente.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Espacio actualizado exitosamente",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = EspacioDto.class))),
            @ApiResponse(responseCode = "404", description = "Espacio no encontrado",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = String.class)))
    })
    @PutMapping("/{id}")
    public ResponseEntity<EspacioDto> updateSpace(
            @PathVariable Long id,
            @RequestBody EspacioDto espacioDto) {
        EspacioDto updated = espacioService.updateEspacio(id, espacioDto);
        return ResponseEntity.ok(updated);
    }

    @Operation(summary = "Eliminar un espacio", description = "Marca un espacio como eliminado (soft delete).")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Espacio eliminado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Espacio no encontrado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSpace(@PathVariable Long id) {
        espacioService.deleteEspacio(id);
        return ResponseEntity.noContent().build();
    }
}