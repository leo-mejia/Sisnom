package com.sisnom.controller;

import com.sisnom.service.NominaService;
import com.sisnom.model.Nomina;
import com.sisnom.repository.NominaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/nomina")
public class NominaController {

    @Autowired
    private NominaService nominaService;

    @Autowired
    private NominaRepository nominaRepository;

    @GetMapping("/periodos")
    public ResponseEntity<List<Map<String, Object>>> getPeriodos() {
        return ResponseEntity.ok(nominaService.getPeriodos());
    }

    @GetMapping("/resumen")
    public ResponseEntity<Map<String, Object>> getResumenPeriodo(
            @RequestParam LocalDate inicio,
            @RequestParam LocalDate fin) {
        return ResponseEntity.ok(nominaService.getResumenPeriodo(inicio, fin));
    }

    @GetMapping("/detalle")
    public ResponseEntity<List<Map<String, Object>>> getDetallePeriodo(
            @RequestParam LocalDate inicio,
            @RequestParam LocalDate fin) {
        return ResponseEntity.ok(nominaService.getDetallePeriodo(inicio, fin));
    }

    @PostMapping("/procesar")
    public ResponseEntity<Map<String, Object>> procesarNomina(
            @RequestParam LocalDate inicio,
            @RequestParam LocalDate fin) {
        return ResponseEntity.ok(nominaService.processPayroll(inicio, fin));
    }

    @PostMapping("/pagar")
    public ResponseEntity<Map<String, Object>> pagarPeriodo(
            @RequestParam LocalDate inicio,
            @RequestParam LocalDate fin) {
        return ResponseEntity.ok(nominaService.pagarPeriodo(inicio, fin));
    }

    @PostMapping("/periodo")
    public ResponseEntity<Map<String, Object>> crearPeriodo(
            @RequestBody Map<String, Object> body) {
        LocalDate inicio = LocalDate.parse((String) body.get("periodo_inicio"));
        LocalDate fin = LocalDate.parse((String) body.get("periodo_fin"));
        return ResponseEntity.ok(nominaService.crearPeriodo(inicio, fin));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> eliminarNomina(@PathVariable Integer id) {
        Map<String, Object> result = new HashMap<>();
        if (!nominaRepository.existsById(id)) {
            result.put("success", false);
            result.put("error", "Nómina no encontrada");
            return ResponseEntity.notFound().build();
        }
        nominaRepository.deleteById(id);
        result.put("success", true);
        result.put("mensaje", "Nómina eliminada");
        return ResponseEntity.ok(result);
    }

    @GetMapping("/todos")
    public ResponseEntity<List<Nomina>> getAllNomina() {
        return ResponseEntity.ok(nominaRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Nomina> getNominaById(@PathVariable Integer id) {
        return nominaRepository.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
}
