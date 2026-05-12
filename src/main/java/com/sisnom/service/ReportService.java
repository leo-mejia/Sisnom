package com.sisnom.service;

import com.sisnom.repository.*;
import com.sisnom.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ReportService {

    @Autowired private EmpleadoRepository empleadoRepository;
    @Autowired private AsistenciaRepository asistenciaRepository;
    @Autowired private SolicitudRepository solicitudRepository;

    public Map<String, Object> generateNominaReport(String periodo) {
        Map<String, Object> report = new HashMap<>();
        
        try {
            List<Empleado> empleados = empleadoRepository.findAll();
            
            // Salario ficticio para demostración: 2.5 millones por empleado activo
            double totalSalarios = empleados.stream()
                .filter(e -> e.getEstado() == Empleado.Estado.activo)
                .count() * 2500000;
            
            double totalDeducciones = totalSalarios * 0.15; // 15% de deducciones
            
            report.put("titulo", "Reporte de Nómina");
            report.put("periodo", periodo != null ? periodo : YearMonth.now().toString());
            report.put("fecha_generacion", LocalDate.now().toString());
            report.put("total_empleados", empleados.size());
            report.put("total_salarios", totalSalarios);
            report.put("total_deducciones", totalDeducciones);
            report.put("total_neto", totalSalarios - totalDeducciones);
            report.put("empleados", empleados.stream()
                .map(e -> {
                    Map<String, Object> empMap = new HashMap<>();
                    empMap.put("nombre", e.getNombres() + " " + e.getApellidos());
                    empMap.put("cargo", e.getCargo() != null ? e.getCargo() : "N/A");
                    empMap.put("salario", 2500000);
                    empMap.put("estado", e.getEstado().toString());
                    return empMap;
                })
                .collect(Collectors.toList()));
            report.put("success", true);
            
        } catch (Exception e) {
            report.put("success", false);
            report.put("error", e.getMessage());
        }
        
        return report;
    }

    public Map<String, Object> generateAsistenciaReport(String mes, Long empleadoId) {
        Map<String, Object> report = new HashMap<>();
        
        try {
            LocalDate now = LocalDate.now();
            YearMonth yearMonth = mes != null ? YearMonth.parse(mes) : YearMonth.from(now);
            
            List<Asistencia> asistencias = asistenciaRepository.findAll().stream()
                .filter(a -> {
                    LocalDate fecha = a.getFecha();
                    return YearMonth.from(fecha).equals(yearMonth) &&
                           (empleadoId == null || a.getEmpleado().getIdEmpleado().equals(empleadoId.intValue()));
                })
                .collect(Collectors.toList());
            
            int totalDias = asistencias.size();
            int diasPresentes = (int) asistencias.stream()
                .filter(a -> a.getEstado() == Asistencia.Estado.presente)
                .count();
            int diasAusentes = (int) asistencias.stream()
                .filter(a -> a.getEstado() == Asistencia.Estado.ausente)
                .count();
            
            report.put("titulo", "Reporte de Asistencia");
            report.put("periodo", yearMonth.toString());
            report.put("fecha_generacion", LocalDate.now().toString());
            report.put("total_registros", totalDias);
            report.put("dias_presentes", diasPresentes);
            report.put("dias_ausentes", diasAusentes);
            report.put("porcentaje_asistencia", totalDias > 0 ? (diasPresentes * 100.0 / totalDias) : 0);
            report.put("asistencias", asistencias.stream()
                .map(a -> {
                    Map<String, Object> asistMap = new HashMap<>();
                    asistMap.put("empleado", a.getEmpleado().getNombres() + " " + a.getEmpleado().getApellidos());
                    asistMap.put("fecha", a.getFecha().toString());
                    asistMap.put("hora_entrada", a.getHoraEntrada() != null ? a.getHoraEntrada().toString() : "N/A");
                    asistMap.put("hora_salida", a.getHoraSalida() != null ? a.getHoraSalida().toString() : "N/A");
                    asistMap.put("estado", a.getEstado().toString());
                    return asistMap;
                })
                .collect(Collectors.toList()));
            report.put("success", true);
            
        } catch (Exception e) {
            report.put("success", false);
            report.put("error", e.getMessage());
        }
        
        return report;
    }

    public Map<String, Object> generateDepartamentosReport() {
        Map<String, Object> report = new HashMap<>();
        
        try {
            List<Empleado> empleados = empleadoRepository.findAll();
            
            Map<String, List<Empleado>> porDepartamento = empleados.stream()
                .collect(Collectors.groupingBy(e -> e.getDepartamento() != null ? e.getDepartamento() : "Sin Asignar"));
            
            report.put("titulo", "Reporte por Departamentos");
            report.put("fecha_generacion", LocalDate.now().toString());
            report.put("total_empleados", empleados.size());
            report.put("departamentos", porDepartamento.entrySet().stream()
                .map(entry -> {
                    Map<String, Object> deptMap = new HashMap<>();
                    deptMap.put("nombre", entry.getKey());
                    deptMap.put("total_empleados", entry.getValue().size());
                    deptMap.put("empleados", entry.getValue().stream()
                        .map(e -> {
                            Map<String, Object> empMap = new HashMap<>();
                            empMap.put("nombre", e.getNombres() + " " + e.getApellidos());
                            empMap.put("cargo", e.getCargo() != null ? e.getCargo() : "N/A");
                            empMap.put("estado", e.getEstado().toString());
                            return empMap;
                        })
                        .collect(Collectors.toList()));
                    return deptMap;
                })
                .collect(Collectors.toList()));
            report.put("success", true);
            
        } catch (Exception e) {
            report.put("success", false);
            report.put("error", e.getMessage());
        }
        
        return report;
    }

    public Map<String, Object> generateSummaryReport() {
        Map<String, Object> report = new HashMap<>();
        
        try {
            List<Empleado> empleados = empleadoRepository.findAll();
            int empleadosActivos = (int) empleados.stream()
                .filter(e -> e.getEstado() == Empleado.Estado.activo)
                .count();
            int empleadosInactivos = empleados.size() - empleadosActivos;
            
            long solicitudesPendientes = solicitudRepository.findAll().stream()
                .count(); // Simulado - todas las solicitudes son "pendientes"
            
            long asistenciasHoy = asistenciaRepository.findAll().stream()
                .filter(a -> a.getFecha().equals(LocalDate.now()))
                .count();
            
            report.put("titulo", "Resumen General del Sistema");
            report.put("fecha_generacion", LocalDate.now().toString());
            report.put("total_empleados", empleados.size());
            report.put("empleados_activos", empleadosActivos);
            report.put("empleados_inactivos", empleadosInactivos);
            report.put("solicitudes_pendientes", solicitudesPendientes);
            report.put("asistencias_hoy", asistenciasHoy);
            report.put("porcentaje_activos", empleados.size() > 0 ? (empleadosActivos * 100.0 / empleados.size()) : 0);
            report.put("success", true);
            
        } catch (Exception e) {
            report.put("success", false);
            report.put("error", e.getMessage());
        }
        
        return report;
    }
}
