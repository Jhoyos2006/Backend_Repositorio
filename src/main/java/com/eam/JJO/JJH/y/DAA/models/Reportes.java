package com.eam.JJO.JJH.y.DAA.models;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class Reportes {

    private String periodo;
    private Long totalUsuarios;
    private Long usuariosActivos;
    private Long totalEspacios;
    private Long totalRecursos;
    private BigDecimal ingresosTotales;
    private BigDecimal pagosPendientes;
    private Double tasaOcupacionPromedio;
    private List<ResourceSummary> recursosMasUsados;
    private List<SpaceSummary> espaciosMasUtilizados;
    private List<PaymentSummary> pagosPorMetodo;
    private List<String> recomendaciones;



    public String getPeriodo() { return periodo; }
    public void setPeriodo(String periodo) { this.periodo = periodo; }

    public Long getTotalUsuarios() { return totalUsuarios; }
    public void setTotalUsuarios(Long totalUsuarios) { this.totalUsuarios = totalUsuarios; }

    public Long getUsuariosActivos() { return usuariosActivos; }
    public void setUsuariosActivos(Long usuariosActivos) { this.usuariosActivos = usuariosActivos; }

    public Long getTotalEspacios() { return totalEspacios; }
    public void setTotalEspacios(Long totalEspacios) { this.totalEspacios = totalEspacios; }

    public Long getTotalRecursos() { return totalRecursos; }
    public void setTotalRecursos(Long totalRecursos) { this.totalRecursos = totalRecursos; }

    public BigDecimal getIngresosTotales() { return ingresosTotales; }
    public void setIngresosTotales(BigDecimal ingresosTotales) { this.ingresosTotales = ingresosTotales; }

    public BigDecimal getPagosPendientes() { return pagosPendientes; }
    public void setPagosPendientes(BigDecimal pagosPendientes) { this.pagosPendientes = pagosPendientes; }

    public Double getTasaOcupacionPromedio() { return tasaOcupacionPromedio; }
    public void setTasaOcupacionPromedio(Double tasaOcupacionPromedio) { this.tasaOcupacionPromedio = tasaOcupacionPromedio; }

    public List<ResourceSummary> getRecursosMasUsados() { return recursosMasUsados; }
    public void setRecursosMasUsados(List<ResourceSummary> recursosMasUsados) { this.recursosMasUsados = recursosMasUsados; }

    public List<SpaceSummary> getEspaciosMasUtilizados() { return espaciosMasUtilizados; }
    public void setEspaciosMasUtilizados(List<SpaceSummary> espaciosMasUtilizados) { this.espaciosMasUtilizados = espaciosMasUtilizados; }

    public List<PaymentSummary> getPagosPorMetodo() { return pagosPorMetodo; }
    public void setPagosPorMetodo(List<PaymentSummary> pagosPorMetodo) { this.pagosPorMetodo = pagosPorMetodo; }

    public List<String> getRecomendaciones() { return recomendaciones; }
    public void setRecomendaciones(List<String> recomendaciones) { this.recomendaciones = recomendaciones; }



    public static class ResourceSummary {
        private String nombre;
        private String tipo;
        private Integer usos;
        private String estado;

        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }

        public String getTipo() { return tipo; }
        public void setTipo(String tipo) { this.tipo = tipo; }

        public Integer getUsos() { return usos; }
        public void setUsos(Integer usos) { this.usos = usos; }

        public String getEstado() { return estado; }
        public void setEstado(String estado) { this.estado = estado; }
    }

    public static class SpaceSummary {
        private String nombre;
        private Integer capacidad;
        private Double ocupacionPromedio;
        private String estado;

        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }

        public Integer getCapacidad() { return capacidad; }
        public void setCapacidad(Integer capacidad) { this.capacidad = capacidad; }

        public Double getOcupacionPromedio() { return ocupacionPromedio; }
        public void setOcupacionPromedio(Double ocupacionPromedio) { this.ocupacionPromedio = ocupacionPromedio; }

        public String getEstado() { return estado; }
        public void setEstado(String estado) { this.estado = estado; }
    }

    public static class PaymentSummary {
        private String metodo;
        private BigDecimal monto;
        private Integer porcentaje;


        public PaymentSummary(String metodo, BigDecimal monto, Integer porcentaje) {
            this.metodo = metodo;
            this.monto = monto;
            this.porcentaje = porcentaje;
        }

        public String getMetodo() { return metodo; }
        public void setMetodo(String metodo) { this.metodo = metodo; }

        public BigDecimal getMonto() { return monto; }
        public void setMonto(BigDecimal monto) { this.monto = monto; }

        public Integer getPorcentaje() { return porcentaje; }
        public void setPorcentaje(Integer porcentaje) { this.porcentaje = porcentaje; }
    }
}