package com.sisnom.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class EmpleadoTest {

    private Empleado empleado;
    private Usuario usuario;

    @BeforeEach
    void setUp() {
        empleado = new Empleado();
        usuario = new Usuario();
        usuario.setIdUsuario(1);
        usuario.setCorreo("test@example.com");
        usuario.setRol(Usuario.Rol.empleado);
    }

    @Test
    void testEmpleadoCreation() {
        // Arrange & Act
        empleado.setIdEmpleado(1);
        empleado.setUsuario(usuario);
        empleado.setNombres("Juan");
        empleado.setApellidos("Pérez");
        empleado.setTipoDocumento(Empleado.TipoDocumento.CC);
        empleado.setNumeroDocumento("123456789");
        empleado.setCorreoPersonal("juan@example.com");
        empleado.setTelefono("3001234567");
        empleado.setDireccion("Calle 1");
        empleado.setCargo("Desarrollador");
        empleado.setFechaInicio(LocalDate.of(2023, 1, 15));
        empleado.setDepartamento("TI");

        // Assert
        assertEquals(1, empleado.getIdEmpleado());
        assertEquals(usuario, empleado.getUsuario());
        assertEquals("Juan", empleado.getNombres());
        assertEquals("Pérez", empleado.getApellidos());
        assertEquals(Empleado.TipoDocumento.CC, empleado.getTipoDocumento());
        assertEquals("123456789", empleado.getNumeroDocumento());
        assertEquals("juan@example.com", empleado.getCorreoPersonal());
        assertEquals("3001234567", empleado.getTelefono());
        assertEquals("Calle 1", empleado.getDireccion());
        assertEquals("Desarrollador", empleado.getCargo());
        assertEquals(LocalDate.of(2023, 1, 15), empleado.getFechaInicio());
        assertEquals("TI", empleado.getDepartamento());
    }

    @Test
    void testEmpleadoDefaultState() {
        // Assert que el estado por defecto es activo
        assertEquals(Empleado.Estado.activo, empleado.getEstado());
    }

    @Test
    void testEmpleadoTipoDocumento() {
        // Assert todos los tipos de documento existen
        assertNotNull(Empleado.TipoDocumento.CC);
        assertNotNull(Empleado.TipoDocumento.CE);
        assertNotNull(Empleado.TipoDocumento.TI);
        assertNotNull(Empleado.TipoDocumento.PAP);
    }

    @Test
    void testEmpleadoEstado() {
        // Assert todos los estados existen
        assertNotNull(Empleado.Estado.activo);
        assertNotNull(Empleado.Estado.inactivo);

        // Test cambio de estado
        empleado.setEstado(Empleado.Estado.inactivo);
        assertEquals(Empleado.Estado.inactivo, empleado.getEstado());

        empleado.setEstado(Empleado.Estado.activo);
        assertEquals(Empleado.Estado.activo, empleado.getEstado());
    }

    @Test
    void testEmpleadoWithRelationship() {
        // Arrange
        empleado.setIdEmpleado(1);
        empleado.setUsuario(usuario);
        empleado.setNombres("Carlos");
        empleado.setApellidos("García");

        // Assert
        assertNotNull(empleado.getUsuario());
        assertEquals(usuario.getCorreo(), empleado.getUsuario().getCorreo());
        assertEquals(Usuario.Rol.empleado, empleado.getUsuario().getRol());
    }

    @Test
    void testEmpleadoWithNullFechaInicio() {
        // Arrange & Act
        empleado.setFechaInicio(null);

        // Assert
        assertNull(empleado.getFechaInicio());
    }

    @Test
    void testEmpleadoWithMultipleTipoDocumento() {
        // Test CC
        empleado.setTipoDocumento(Empleado.TipoDocumento.CC);
        assertEquals(Empleado.TipoDocumento.CC, empleado.getTipoDocumento());

        // Test CE
        empleado.setTipoDocumento(Empleado.TipoDocumento.CE);
        assertEquals(Empleado.TipoDocumento.CE, empleado.getTipoDocumento());

        // Test TI
        empleado.setTipoDocumento(Empleado.TipoDocumento.TI);
        assertEquals(Empleado.TipoDocumento.TI, empleado.getTipoDocumento());

        // Test PAP
        empleado.setTipoDocumento(Empleado.TipoDocumento.PAP);
        assertEquals(Empleado.TipoDocumento.PAP, empleado.getTipoDocumento());
    }

    @Test
    void testEmpleadoWithAllFields() {
        // Act - Configurar todos los campos
        empleado.setIdEmpleado(100);
        empleado.setUsuario(usuario);
        empleado.setNombres("Ana María");
        empleado.setApellidos("Rodríguez López");
        empleado.setTipoDocumento(Empleado.TipoDocumento.CC);
        empleado.setNumeroDocumento("987654321");
        empleado.setCorreoPersonal("ana@example.com");
        empleado.setTelefono("3109876543");
        empleado.setDireccion("Calle Principal 123");
        empleado.setCargo("Gerente");
        empleado.setFechaInicio(LocalDate.of(2020, 6, 1));
        empleado.setDepartamento("Recursos Humanos");
        empleado.setEstado(Empleado.Estado.activo);

        // Assert - Verificar todos los campos
        assertEquals(100, empleado.getIdEmpleado());
        assertEquals(usuario, empleado.getUsuario());
        assertEquals("Ana María", empleado.getNombres());
        assertEquals("Rodríguez López", empleado.getApellidos());
        assertEquals(Empleado.TipoDocumento.CC, empleado.getTipoDocumento());
        assertEquals("987654321", empleado.getNumeroDocumento());
        assertEquals("ana@example.com", empleado.getCorreoPersonal());
        assertEquals("3109876543", empleado.getTelefono());
        assertEquals("Calle Principal 123", empleado.getDireccion());
        assertEquals("Gerente", empleado.getCargo());
        assertEquals(LocalDate.of(2020, 6, 1), empleado.getFechaInicio());
        assertEquals("Recursos Humanos", empleado.getDepartamento());
        assertEquals(Empleado.Estado.activo, empleado.getEstado());
    }
}
