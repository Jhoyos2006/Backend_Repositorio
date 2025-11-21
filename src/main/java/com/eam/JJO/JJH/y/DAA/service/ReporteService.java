package com.eam.JJO.JJH.y.DAA.service;

import com.eam.JJO.JJH.y.DAA.models.Reportes;
import com.eam.JJO.JJH.y.DAA.repository.UserRepository;
import com.eam.JJO.JJH.y.DAA.repository.EspacioRepository;
import com.eam.JJO.JJH.y.DAA.repository.RecursoRepository;
import com.eam.JJO.JJH.y.DAA.repository.ReservaRepository;
import com.eam.JJO.JJH.y.DAA.repository.PagoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class ReporteService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EspacioRepository espacioRepository;

    @Autowired
    private RecursoRepository recursoRepository;

    @Autowired
    private ReservaRepository reservaRepository;

    @Autowired
    private PagoRepository pagoRepository;

    /**
     * Genera un reporte general del sistema.
     */
    public Reportes getGeneralReport() {
        Reportes report = new Reportes();
        report.setPeriodo(LocalDate.now().toString());

        // Datos generales
        report.setTotalUsuarios(userRepository.count());
        report.setUsuariosActivos(userRepository.countByStatus("ACTIVE"));
        report.setTotalEspacios(espacioRepository.count());
        report.setTotalRecursos(recursoRepository.count());

        // Financiero
        report.setIngresosTotales(pagoRepository.sumaTotalPagos());
        report.setPagosPendientes(pagoRepository.sumaPorEstado("PENDIENTE"));

        // Tasa promedio de ocupación (simulada)
        report.setTasaOcupacionPromedio(0.75);

        // Recursos más usados (datos simulados, pero usando objetos reales)
        List<Reportes.ResourceSummary> recursosTop = new ArrayList<>();

        for (int i = 0; i < 3; i++) {
            Reportes.ResourceSummary rs = new Reportes.ResourceSummary();
            rs.setNombre("Proyector " + (i + 1));
            rs.setTipo("proyector");
            rs.setUsos(25 + i * 10);
            rs.setEstado("DISPONIBLE");
            recursosTop.add(rs);
        }
        report.setRecursosMasUsados(recursosTop);

        // Espacios más utilizados (simulado)
        List<Reportes.SpaceSummary> espaciosTop = new ArrayList<>();

        for (int i = 0; i < 2; i++) {
            Reportes.SpaceSummary ss = new Reportes.SpaceSummary();
            ss.setNombre("Sala A" + i);
            ss.setCapacidad(8);
            ss.setOcupacionPromedio(0.8);
            ss.setEstado("ACTIVE");
            espaciosTop.add(ss);
        }
        report.setEspaciosMasUtilizados(espaciosTop);

        // Pagos por método (simulado)
        List<Reportes.PaymentSummary> pagosPorMetodo = new ArrayList<>();
        pagosPorMetodo.add(new Reportes.PaymentSummary("TARJETA", BigDecimal.valueOf(1200), 60));
        pagosPorMetodo.add(new Reportes.PaymentSummary("TRANSFERENCIA", BigDecimal.valueOf(600), 30));
        pagosPorMetodo.add(new Reportes.PaymentSummary("EFECTIVO", BigDecimal.valueOf(200), 10));
        report.setPagosPorMetodo(pagosPorMetodo);


        report.setRecomendaciones(List.of(
                "Aumentar número de salas pequeñas",
                "Agregar más cargadores USB-C"
        ));

        return report;
    }


    public Reportes getMonthlyReport(Integer year, Integer month) {
        Reportes report = new Reportes();
        String periodo = year + "-" + String.format("%02d", month);
        report.setPeriodo(periodo);


        report.setTotalUsuarios(147L);
        report.setIngresosTotales(BigDecimal.valueOf(28450.00));

        return report;
    }


    public Reportes getReportBySpace(Long spaceId) {
        Reportes report = new Reportes();

        long reservasCount = reservaRepository.countByEspacioId(spaceId);
        long recursosCount = recursoRepository.countByEspacioId(spaceId);

        report.setPeriodo(LocalDate.now().toString());
        report.setTotalRecursos(recursosCount);
        report.setTasaOcupacionPromedio(reservasCount > 0 ? 0.7 : 0.0);

        return report;
    }



    public Reportes getFinancialReport() {
        Reportes report = new Reportes();

        report.setPeriodo(LocalDate.now().toString());
        report.setIngresosTotales(pagoRepository.sumaTotalPagos());
        report.setPagosPendientes(pagoRepository.sumaPorEstado("PENDIENTE"));

        return report;
    }


    public Reportes getResourceTopUsageReport() {
        Reportes report = new Reportes();

        List<Reportes.ResourceSummary> top = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            Reportes.ResourceSummary rs = new Reportes.ResourceSummary();
            rs.setNombre("Impresora " + i);
            rs.setTipo("equipo");
            rs.setUsos(40 + i * 5);
            rs.setEstado("EN_USO");
            top.add(rs);
        }
        report.setRecursosMasUsados(top);
        report.setPeriodo(LocalDate.now().toString());

        return report;
    }
}