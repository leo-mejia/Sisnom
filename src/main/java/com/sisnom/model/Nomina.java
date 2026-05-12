package com.sisnom.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})

@Entity
@Table(name = "nomina")
public class Nomina {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_nomina")
    private Integer idNomina;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_empleado", nullable = false)
    private Empleado empleado;

    @Column(name = "periodo_inicio", nullable = false)
    private LocalDate periodoInicio;

    @Column(name = "periodo_fin", nullable = false)
    private LocalDate periodoFin;

    @Column(name = "total_devengado", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalDevengado = BigDecimal.ZERO;

    @Column(name = "deducciones", precision = 10, scale = 2)
    private BigDecimal deducciones = BigDecimal.ZERO;

    @Column(name = "bonificaciones", precision = 10, scale = 2)
    private BigDecimal bonificaciones = BigDecimal.ZERO;

    @Column(name = "total_pagado", precision = 10, scale = 2)
    private BigDecimal totalPagado = BigDecimal.ZERO;

    @Column(name = "fecha_pago")
    private LocalDate fechaPago;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado")
    private Estado estado = Estado.borrador;

    public enum Estado { borrador, procesada, pagada }

    @PrePersist
    @PreUpdate
    protected void calcularTotal() {
        if (totalDevengado == null) totalDevengado = BigDecimal.ZERO;
        if (deducciones == null) deducciones = BigDecimal.ZERO;
        if (bonificaciones == null) bonificaciones = BigDecimal.ZERO;
        this.totalPagado = totalDevengado.subtract(deducciones).add(bonificaciones);
    }

    // Getters and Setters
    public Integer getIdNomina() { return idNomina; }
    public void setIdNomina(Integer idNomina) { this.idNomina = idNomina; }
    
    public Empleado getEmpleado() { return empleado; }
    public void setEmpleado(Empleado empleado) { this.empleado = empleado; }
    
    public LocalDate getPeriodoInicio() { return periodoInicio; }
    public void setPeriodoInicio(LocalDate periodoInicio) { this.periodoInicio = periodoInicio; }
    
    public LocalDate getPeriodoFin() { return periodoFin; }
    public void setPeriodoFin(LocalDate periodoFin) { this.periodoFin = periodoFin; }
    
    public BigDecimal getTotalDevengado() { return totalDevengado; }
    public void setTotalDevengado(BigDecimal totalDevengado) { this.totalDevengado = totalDevengado; }
    
    public BigDecimal getDeducciones() { return deducciones; }
    public void setDeducciones(BigDecimal deducciones) { this.deducciones = deducciones; }
    
    public BigDecimal getBonificaciones() { return bonificaciones; }
    public void setBonificaciones(BigDecimal bonificaciones) { this.bonificaciones = bonificaciones; }
    
    public BigDecimal getTotalPagado() { return totalPagado; }
    public void setTotalPagado(BigDecimal totalPagado) { this.totalPagado = totalPagado; }
    
    public LocalDate getFechaPago() { return fechaPago; }
    public void setFechaPago(LocalDate fechaPago) { this.fechaPago = fechaPago; }
    
    public Estado getEstado() { return estado; }
    public void setEstado(Estado estado) { this.estado = estado; }
}
