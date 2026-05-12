package com.sisnom.repository;

import com.sisnom.model.Contrato;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContratoRepository extends JpaRepository<Contrato, Integer> {

    // Find all contracts for an employee
    List<Contrato> findByEmpleadoIdEmpleado(Integer idEmpleado);

    // Find active contracts for an employee
    List<Contrato> findByEmpleadoIdEmpleadoAndEstado(Integer idEmpleado, Contrato.Estado estado);
}
