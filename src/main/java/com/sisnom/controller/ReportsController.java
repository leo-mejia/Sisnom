package com.sisnom.controller;

import com.sisnom.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/reportes")
public class ReportsController {

    @Autowired private ReportService reportService;

    @GetMapping("/nomina")
    public ResponseEntity<Map<String, Object>> getNominaReport(
            @RequestParam(required = false) String periodo) {
        return ResponseEntity.ok(reportService.generateNominaReport(periodo));
    }

    @GetMapping("/asistencia")
    public ResponseEntity<Map<String, Object>> getAsistenciaReport(
            @RequestParam(required = false) String mes,
            @RequestParam(required = false) Long empleadoId) {
        return ResponseEntity.ok(reportService.generateAsistenciaReport(mes, empleadoId));
    }

    @GetMapping("/departamentos")
    public ResponseEntity<Map<String, Object>> getDepartamentosReport() {
        return ResponseEntity.ok(reportService.generateDepartamentosReport());
    }

    @GetMapping("/resumen")
    public ResponseEntity<Map<String, Object>> getSummaryReport() {
        return ResponseEntity.ok(reportService.generateSummaryReport());
    }
}
