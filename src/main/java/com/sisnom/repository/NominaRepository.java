package com.sisnom.repository;

import com.sisnom.model.Nomina;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface NominaRepository extends JpaRepository<Nomina, Integer> {

// Find all nomina records for an employee
    List<Nomina> findByEmpleado_IdEmpleado(Integer idEmpleado);

    // Find nomina records by period
    @Query("SELECT n FROM Nomina n WHERE n.periodoInicio = :inicio AND n.periodoFin = :fin")
    List<Nomina> findByPeriodo(@Param("inicio") LocalDate inicio, @Param("fin") LocalDate fin);

    // Find nomina by employee and period
    @Query("SELECT n FROM Nomina n WHERE n.empleado.idEmpleado = :idEmpleado AND n.periodoInicio = :inicio AND n.periodoFin = :fin")
    Optional<Nomina> findByEmpleadoAndPeriodo(
        @Param("idEmpleado") Integer idEmpleado,
        @Param("inicio") LocalDate inicio,
        @Param("fin") LocalDate fin
    );

// Get total payroll for a period
    @Query("SELECT SUM(n.totalPagado) FROM Nomina n WHERE n.periodoInicio = :inicio AND n.periodoFin = :fin")
    Double getTotalPeriodo(@Param("inicio") LocalDate inicio, @Param("fin") LocalDate fin);

    // Get all unique periods
    @Query("SELECT DISTINCT n.periodoInicio, n.periodoFin FROM Nomina n ORDER BY n.periodoInicio DESC")
    List<Object[]> getDistinctPeriodos();

// Find nomina by estado
    List<Nomina> findByEstado(Nomina.Estado estado);
}
