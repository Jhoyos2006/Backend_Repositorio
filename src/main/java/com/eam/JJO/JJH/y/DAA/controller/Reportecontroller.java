package com.eam.JJO.JJH.y.DAA.controller;

import com.eam.JJO.JJH.y.DAA.models.Reportes;
import com.eam.JJO.JJH.y.DAA.service.ReporteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/reports")
@Tag(name = "Reportes", description = "Generación de reportes administrativos sobre el funcionamiento del co-working")
public class Reportecontroller {

    @Autowired
    private ReporteService reporteService;

    @Operation(summary = "Obtener reporte general del co-working", description = "Retorna un resumen estadístico del sistema en un período específico.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Reporte generado exitosamente",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Reportes.class))),
            @ApiResponse(responseCode = "404", description = "No hay datos disponibles para el período solicitado",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = String.class)))
    })
    @GetMapping("/general")
    public ResponseEntity<Reportes> getGeneralReport() {
        Reportes report = reporteService.getGeneralReport();
        return ResponseEntity.ok(report);
    }

    @Operation(summary = "Obtener reporte mensual", description = "Retorna un reporte detallado para un mes y año específicos.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Reporte mensual generado exitosamente",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Reportes.class))),
            @ApiResponse(responseCode = "400", description = "Formato de fecha inválido o período no válido",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = String.class)))
    })
    @GetMapping("/monthly/{year}/{month}")
    public ResponseEntity<Reportes> getMonthlyReport(
            @PathVariable Integer year,
            @PathVariable Integer month) {
        if (year < 2020 || month < 1 || month > 12) {
            return ResponseEntity.badRequest().body(null);
        }
        Reportes report = reporteService.getMonthlyReport(year, month);
        return ResponseEntity.ok(report);
    }

    @Operation(summary = "Obtener reporte por espacio", description = "Retorna métricas de uso por espacio específico.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Reporte por espacio generado exitosamente",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Reportes.class))),
            @ApiResponse(responseCode = "404", description = "Espacio no encontrado",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = String.class)))
    })
    @GetMapping("/by-space/{spaceId}")
    public ResponseEntity<Reportes> getReportBySpace(@PathVariable Long spaceId) {
        Reportes report = reporteService.getReportBySpace(spaceId);
        return ResponseEntity.ok(report);
    }

    @Operation(summary = "Obtener reporte financiero", description = "Retorna un desglose de ingresos, pagos pendientes y métodos de pago.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Reporte financiero generado exitosamente",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Reportes.class))),
            @ApiResponse(responseCode = "404", description = "No hay transacciones registradas",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = String.class)))
    })
    @GetMapping("/financial")
    public ResponseEntity<Reportes> getFinancialReport() {
        Reportes report = reporteService.getFinancialReport();
        return ResponseEntity.ok(report);
    }

    @Operation(summary = "Obtener reporte de recursos más utilizados", description = "Retorna lista de recursos ordenados por frecuencia de uso.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Reporte de recursos generado exitosamente",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Reportes.class))),
            @ApiResponse(responseCode = "404", description = "No hay datos de uso de recursos",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = String.class)))
    })
    @GetMapping("/resources/top")
    public ResponseEntity<Reportes> getResourceTopUsageReport() {
        Reportes report = reporteService.getResourceTopUsageReport();
        return ResponseEntity.ok(report);
    }
}