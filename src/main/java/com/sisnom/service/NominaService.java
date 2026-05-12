package com.sisnom.service;

import com.sisnom.model.*;
import com.sisnom.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class NominaService {

    @Autowired private NominaRepository nominaRepository;
    @Autowired private EmpleadoRepository empleadoRepository;
    @Autowired private ContratoRepository contratoRepository;
    @Autowired private AsistenciaRepository asistenciaRepository;

    // Constants for calculations
    private static final BigDecimal SALUD_RATE = new BigDecimal("0.04");
    private static final BigDecimal PENSION_RATE = new BigDecimal("0.04");
    private static final BigDecimal ARP_RATE = new BigDecimal("0.00522");

    @Transactional
    public Map<String, Object> createPeriod(LocalDate inicio, LocalDate fin) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            List<Nomina> existing = nominaRepository.findByPeriodo(inicio, fin);
            if (!existing.isEmpty()) {
                result.put("success", false);
                result.put("error", "Ya existe una nómina para el período especificado");
                return result;
            }

            List<Empleado> empleados = empleadoRepository.findAll().stream()
                .filter(e -> e.getEstado() == Empleado.Estado.activo)
                .collect(Collectors.toList());

            int count = 0;
            for (Empleado emp : empleados) {
                createNominaForEmployee(emp, inicio, fin);
                count++;
            }

            result.put("success", true);
            result.put("message", "Período creado con " + count + " empleados");
            result.put("empleados", count);
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("error", e.getMessage());
        }
        
        return result;
    }

    @Transactional
    public Map<String, Object> processPeriod(LocalDate inicio, LocalDate fin) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            List<Nomina> nominas = nominaRepository.findByPeriodo(inicio, fin);
            if (nominas.isEmpty()) {
                result.put("success", false);
                result.put("error", "No existe nómina para el período especificado");
                return result;
            }

            double totalDevengado = 0;
            double totalDeducciones = 0;
            double totalPagado = 0;

            for (Nomina nomina : nominas) {
                calculateNomina(nomina);
                nomina.setEstado(Nomina.Estado.procesada);
                nominaRepository.save(nomina);
                
                totalDevengado += nomina.getTotalDevengado().doubleValue();
                totalDeducciones += nomina.getDeducciones().doubleValue();
                totalPagado += nomina.getTotalPagado().doubleValue();
            }

            result.put("success", true);
            result.put("message", "Período procesado correctamente");
            result.put("total_devengado", totalDevengado);
            result.put("total_deducciones", totalDeducciones);
            result.put("total_pagado", totalPagado);
            result.put("empleados", nominas.size());
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("error", e.getMessage());
        }
        
        return result;
    }

    public List<Map<String, Object>> getAllPeriods() {
        List<Object[]> periods = nominaRepository.getDistinctPeriodos();
        return periods.stream()
            .map(arr -> {
                Map<String, Object> p = new HashMap<>();
                p.put("inicio", arr[0]);
                p.put("fin", arr[1]);
                return p;
            })
            .collect(Collectors.toList());
    }

    public List<Map<String, Object>> getPeriodos() {
        return getAllPeriods();
    }

    public Map<String, Object> getResumenPeriodo(LocalDate inicio, LocalDate fin) {
        return getPeriodDetails(inicio, fin);
    }

    public List<Map<String, Object>> getDetallePeriodo(LocalDate inicio, LocalDate fin) {
        Map<String, Object> details = getPeriodDetails(inicio, fin);
        if (details.get("nominas") != null) {
            return (List<Map<String, Object>>) details.get("nominas");
        }
        return new ArrayList<>();
    }

    public Map<String, Object> processPayroll(LocalDate inicio, LocalDate fin) {
        return processPeriod(inicio, fin);
    }

    public Map<String, Object> pagarPeriodo(LocalDate inicio, LocalDate fin) {
        return markAsPaid(inicio, fin);
    }

    public Map<String, Object> crearPeriodo(LocalDate inicio, LocalDate fin) {
        return createPeriod(inicio, fin);
    }

    public Map<String, Object> deleteNomina(Integer id) {
        Map<String, Object> result = new HashMap<>();
        
        if (!nominaRepository.existsById(id)) {
            result.put("success", false);
            result.put("error", "Nómina no encontrada");
            return result;
        }
        
        nominaRepository.deleteById(id);
        result.put("success", true);
        result.put("message", "Nómina eliminada");
        
        return result;
    }

    public Map<String, Object> getPeriodDetails(LocalDate inicio, LocalDate fin) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            List<Nomina> nominas = nominaRepository.findByPeriodo(inicio, fin);
            if (nominas.isEmpty()) {
                result.put("success", false);
                result.put("error", "No existe nómina para el período");
                return result;
            }

            Nomina.Estado estado = nominas.get(0).getEstado();
            double totalDevengado = nominas.stream()
                .mapToDouble(n -> n.getTotalDevengado().doubleValue())
                .sum();
            double totalDeducciones = nominas.stream()
                .mapToDouble(n -> n.getDeducciones().doubleValue())
                .sum();
            double totalPagado = nominas.stream()
                .mapToDouble(n -> n.getTotalPagado().doubleValue())
                .sum();

            result.put("success", true);
            result.put("periodo_inicio", inicio);
            result.put("periodo_fin", fin);
            result.put("estado", estado.toString());
            result.put("total_empleados", nominas.size());
            result.put("total_devengado", totalDevengado);
            result.put("total_deducciones", totalDeducciones);
            result.put("total_pagado", totalPagado);
            result.put("nominas", nominas.stream()
                .map(this::nominaToMap)
                .collect(Collectors.toList()));
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("error", e.getMessage());
        }
        
        return result;
    }

    @Transactional
    public Map<String, Object> markAsPaid(LocalDate inicio, LocalDate fin) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            List<Nomina> nominas = nominaRepository.findByPeriodo(inicio, fin);
            for (Nomina nomina : nominas) {
                nomina.setEstado(Nomina.Estado.pagada);
                nomina.setFechaPago(LocalDate.now());
                nominaRepository.save(nomina);
            }

            result.put("success", true);
            result.put("message", "Nómina marcada como pagada");
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("error", e.getMessage());
        }
        
        return result;
    }

    private BigDecimal calculateAttendanceBonus(Empleado emp, LocalDate inicio, LocalDate fin) {
        List<Asistencia> asist = asistenciaRepository.findAll().stream()
            .filter(a -> a.getEmpleado().getIdEmpleado().equals(emp.getIdEmpleado()))
            .filter(a -> !a.getFecha().isBefore(inicio) && !a.getFecha().isAfter(fin))
            .collect(Collectors.toList());

        long presentes = asist.stream()
            .filter(a -> a.getEstado() == Asistencia.Estado.presente)
            .count();
        long diasLaborables = asist.size();

        if (diasLaborables == 0) return BigDecimal.ZERO;

        double porcentaje = (presentes * 100.0) / diasLaborables;
        
        if (porcentaje >= 100) {
            return new BigDecimal("50000");
        } else if (porcentaje >= 90) {
            return new BigDecimal("25000");
        } else if (porcentaje >= 80) {
            return new BigDecimal("10000");
        }
        
        return BigDecimal.ZERO;
    }

    private void createNominaForEmployee(Empleado emp, LocalDate inicio, LocalDate fin) {
        List<Contrato> contratos = contratoRepository
            .findByEmpleadoIdEmpleadoAndEstado(emp.getIdEmpleado(), Contrato.Estado.activo);
        
        BigDecimal salarioBase = BigDecimal.ZERO;
        if (!contratos.isEmpty()) {
            salarioBase = contratos.get(0).getSalarioBase();
        }

        BigDecimal attendanceBonus = calculateAttendanceBonus(emp, inicio, fin);

        Nomina nomina = new Nomina();
        nomina.setEmpleado(emp);
        nomina.setPeriodoInicio(inicio);
        nomina.setPeriodoFin(fin);
        nomina.setTotalDevengado(salarioBase.add(attendanceBonus));
        nomina.setDeducciones(BigDecimal.ZERO);
        nomina.setBonificaciones(attendanceBonus);
        nomina.setTotalPagado(salarioBase);
        nomina.setEstado(Nomina.Estado.borrador);

        nominaRepository.save(nomina);
    }

    private void calculateNomina(Nomina nomina) {
        BigDecimal devengado = nomina.getTotalDevengado();
        BigDecimal salud = devengado.multiply(SALUD_RATE).setScale(2, RoundingMode.HALF_UP);
        BigDecimal pension = devengado.multiply(PENSION_RATE).setScale(2, RoundingMode.HALF_UP);
        BigDecimal arp = devengado.multiply(ARP_RATE).setScale(2, RoundingMode.HALF_UP);

        BigDecimal totalDeducciones = salud.add(pension).add(arp);
        nomina.setDeducciones(totalDeducciones);

        BigDecimal totalPagado = devengado.subtract(totalDeducciones)
            .add(nomina.getBonificaciones() != null ? nomina.getBonificaciones() : BigDecimal.ZERO);
        nomina.setTotalPagado(totalPagado);
    }

    private Map<String, Object> nominaToMap(Nomina nomina) {
        Map<String, Object> map = new HashMap<>();
        map.put("id", nomina.getIdNomina());
        map.put("empleado", nomina.getEmpleado().getNombres() + " " + nomina.getEmpleado().getApellidos());
        map.put("cargo", nomina.getEmpleado().getCargo());
        map.put("total_devengado", nomina.getTotalDevengado());
        map.put("deducciones", nomina.getDeducciones());
        map.put("bonificaciones", nomina.getBonificaciones());
        map.put("total_pagado", nomina.getTotalPagado());
        map.put("estado", nomina.getEstado().toString());
        map.put("periodo_inicio", nomina.getPeriodoInicio());
        map.put("periodo_fin", nomina.getPeriodoFin());
        return map;
    }
}
