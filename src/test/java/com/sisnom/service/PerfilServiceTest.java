package com.sisnom.service;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.sisnom.dto.ApiResponse;
import com.sisnom.dto.PerfilResponse;
import com.sisnom.dto.PerfilUpdateRequest;
import com.sisnom.model.Empleado;
import com.sisnom.model.Usuario;
import com.sisnom.repository.EmpleadoRepository;

@ExtendWith(MockitoExtension.class)
@DisplayName("PerfilService Tests")
class PerfilServiceTest {

    @Mock
    private EmpleadoRepository empleadoRepository;

    @InjectMocks
    private PerfilService perfilService;

    private Usuario usuarioTest;
    private Empleado empleadoTest;

    @BeforeEach
    void setUp() {
        // Configurar usuario de prueba
        usuarioTest = new Usuario();
        usuarioTest.setIdUsuario(1);
        usuarioTest.setCorreo("test@example.com");
        usuarioTest.setNombreUsuario("testuser");
        usuarioTest.setRol(Usuario.Rol.empleado);

        // Configurar empleado de prueba
        empleadoTest = new Empleado();
        empleadoTest.setIdEmpleado(1);
        empleadoTest.setUsuario(usuarioTest);
        empleadoTest.setNombres("Juan");
        empleadoTest.setApellidos("Pérez");
        empleadoTest.setCorreoPersonal("juan.perez@example.com");
        empleadoTest.setTelefono("3001234567");
        empleadoTest.setDireccion("Calle 1 #2-3");
        empleadoTest.setCargo("Desarrollador");
        empleadoTest.setDepartamento("TI");
        empleadoTest.setFechaInicio(LocalDate.of(2023, 1, 15));
        empleadoTest.setEstado(Empleado.Estado.activo);
    }

    // ======================== TESTS PARA OBTENER PERFIL ========================

    @Test
    void testObtenerPerfil_SuccessfulWithActiveEmployee() {
        // Arrange
        when(empleadoRepository.findByUsuarioCorreo("test@example.com"))
                .thenReturn(Optional.of(empleadoTest));

        // Act
        PerfilResponse response = perfilService.obtenerPerfil("test@example.com");

        // Assert
        assertNotNull(response);
        assertTrue(response.isSuccess());
        assertEquals(1, response.getIdEmpleado());
        assertEquals("Juan", response.getNombres());
        assertEquals("Pérez", response.getApellidos());
        assertEquals("juan.perez@example.com", response.getCorreo());
        assertEquals("3001234567", response.getTelefono());
        assertEquals("Calle 1 #2-3", response.getDireccion());
        assertEquals("Desarrollador", response.getCargo());
        assertEquals("TI", response.getDepartamento());
        assertEquals("2023-01-15", response.getFechaInicio());
        assertEquals("empleado", response.getRol());

        verify(empleadoRepository).findByUsuarioCorreo("test@example.com");
    }

    @Test
    void testObtenerPerfil_FailWithNonExistentEmployee() {
        // Arrange
        when(empleadoRepository.findByUsuarioCorreo("nonexistent@example.com"))
                .thenReturn(Optional.empty());

        // Act
        PerfilResponse response = perfilService.obtenerPerfil("nonexistent@example.com");

        // Assert
        assertNotNull(response);
        assertFalse(response.isSuccess());
        assertEquals("Empleado no encontrado", response.getMensaje());

        verify(empleadoRepository).findByUsuarioCorreo("nonexistent@example.com");
    }

    @Test
    void testObtenerPerfil_FailWithInactiveEmployee() {
        // Arrange
        empleadoTest.setEstado(Empleado.Estado.inactivo);
        when(empleadoRepository.findByUsuarioCorreo("test@example.com"))
                .thenReturn(Optional.of(empleadoTest));

        // Act
        PerfilResponse response = perfilService.obtenerPerfil("test@example.com");

        // Assert
        assertNotNull(response);
        assertFalse(response.isSuccess());
        assertEquals("Empleado no activo", response.getMensaje());
    }

    @Test
    void testObtenerPerfil_FailWithNullState() {
        // Arrange
        empleadoTest.setEstado(null);
        when(empleadoRepository.findByUsuarioCorreo("test@example.com"))
                .thenReturn(Optional.of(empleadoTest));

        // Act
        PerfilResponse response = perfilService.obtenerPerfil("test@example.com");

        // Assert
        assertNotNull(response);
        assertFalse(response.isSuccess());
        assertEquals("Empleado no activo", response.getMensaje());
    }

    @Test
    void testObtenerPerfil_WithNullFechaInicio() {
        // Arrange
        empleadoTest.setFechaInicio(null);
        when(empleadoRepository.findByUsuarioCorreo("test@example.com"))
                .thenReturn(Optional.of(empleadoTest));

        // Act
        PerfilResponse response = perfilService.obtenerPerfil("test@example.com");

        // Assert
        assertTrue(response.isSuccess());
        assertEquals("", response.getFechaInicio());
    }

    // ======================== TESTS PARA ACTUALIZAR PERFIL ========================

    @Test
    void testActualizarPerfil_Successful() {
        // Arrange
        PerfilUpdateRequest updateRequest = new PerfilUpdateRequest();
        updateRequest.setNombres("Carlos");
        updateRequest.setApellidos("García");
        updateRequest.setCorreo("carlos.garcia@example.com");
        updateRequest.setTelefono("3109876543");
        updateRequest.setDireccion("Calle 2 #4-5");
        updateRequest.setCargo("Senior Developer");
        updateRequest.setDepartamento("Backend");

        when(empleadoRepository.findByUsuarioCorreo("test@example.com"))
                .thenReturn(Optional.of(empleadoTest));
        when(empleadoRepository.save(any(Empleado.class)))
                .thenReturn(empleadoTest);

        // Act
        ApiResponse response = perfilService.actualizarPerfil("test@example.com", updateRequest);

        // Assert
        assertNotNull(response);
        assertTrue(response.isSuccess());
        assertEquals("Perfil actualizado correctamente", response.getMensaje());

        verify(empleadoRepository).findByUsuarioCorreo("test@example.com");
        verify(empleadoRepository).save(argThat(e ->
            e.getNombres().equals("Carlos") &&
            e.getApellidos().equals("García") &&
            e.getCargo().equals("Senior Developer")
        ));
    }

    @Test
    void testActualizarPerfil_FailWithNonExistentEmployee() {
        // Arrange
        PerfilUpdateRequest updateRequest = new PerfilUpdateRequest();

        when(empleadoRepository.findByUsuarioCorreo("nonexistent@example.com"))
                .thenReturn(Optional.empty());

        // Act
        ApiResponse response = perfilService.actualizarPerfil("nonexistent@example.com", updateRequest);

        // Assert
        assertNotNull(response);
        assertFalse(response.isSuccess());
        assertEquals("Empleado no encontrado", response.getMensaje());

        verify(empleadoRepository, never()).save(any(Empleado.class));
    }

    @Test
    void testActualizarPerfil_PartialUpdate() {
        // Arrange
        PerfilUpdateRequest updateRequest = new PerfilUpdateRequest();
        updateRequest.setNombres("Juan");
        updateRequest.setApellidos("López");
        updateRequest.setCorreo(null);  // No actualizar correo
        updateRequest.setTelefono("3001111111");
        updateRequest.setDireccion(null);
        updateRequest.setCargo(null);
        updateRequest.setDepartamento(null);

        when(empleadoRepository.findByUsuarioCorreo("test@example.com"))
                .thenReturn(Optional.of(empleadoTest));
        when(empleadoRepository.save(any(Empleado.class)))
                .thenReturn(empleadoTest);

        // Act
        ApiResponse response = perfilService.actualizarPerfil("test@example.com", updateRequest);

        // Assert
        assertTrue(response.isSuccess());
        verify(empleadoRepository).save(any(Empleado.class));
    }

    // ======================== TESTS PARA ELIMINAR PERFIL ========================

    @Test
    void testEliminarPerfil_Successful() {
        // Arrange
        when(empleadoRepository.findByUsuarioCorreo("test@example.com"))
                .thenReturn(Optional.of(empleadoTest));
        when(empleadoRepository.save(any(Empleado.class)))
                .thenReturn(empleadoTest);

        // Act
        ApiResponse response = perfilService.eliminarPerfil("test@example.com");

        // Assert
        assertNotNull(response);
        assertTrue(response.isSuccess());
        assertEquals("Perfil eliminado correctamente", response.getMensaje());

        verify(empleadoRepository).findByUsuarioCorreo("test@example.com");
        verify(empleadoRepository).save(argThat(e ->
            e.getEstado() == Empleado.Estado.inactivo
        ));
    }

    @Test
    void testEliminarPerfil_FailWithNonExistentEmployee() {
        // Arrange
        when(empleadoRepository.findByUsuarioCorreo("nonexistent@example.com"))
                .thenReturn(Optional.empty());

        // Act
        ApiResponse response = perfilService.eliminarPerfil("nonexistent@example.com");

        // Assert
        assertNotNull(response);
        assertFalse(response.isSuccess());
        assertEquals("Empleado no encontrado", response.getMensaje());

        verify(empleadoRepository, never()).save(any(Empleado.class));
    }

    @Test
    void testEliminarPerfil_MarksAsInactive() {
        // Arrange
        when(empleadoRepository.findByUsuarioCorreo("test@example.com"))
                .thenReturn(Optional.of(empleadoTest));
        when(empleadoRepository.save(any(Empleado.class)))
                .thenReturn(empleadoTest);

        // Pre-condition
        assertEquals(Empleado.Estado.activo, empleadoTest.getEstado());

        // Act
        ApiResponse response = perfilService.eliminarPerfil("test@example.com");

        // Assert
        assertTrue(response.isSuccess());
        verify(empleadoRepository).save(argThat(e ->
            e.getEstado() == Empleado.Estado.inactivo
        ));
    }

    // ======================== TESTS DE INTEGRACIÓN ========================

    @Test
    void testWorkflow_GetUpdateDelete() {
        // Arrange
        when(empleadoRepository.findByUsuarioCorreo("test@example.com"))
                .thenReturn(Optional.of(empleadoTest));

        // Act 1: Obtener perfil
        PerfilResponse obtenerResponse = perfilService.obtenerPerfil("test@example.com");
        assertTrue(obtenerResponse.isSuccess());

        // Arrange 2: Preparar actualización
        PerfilUpdateRequest updateRequest = new PerfilUpdateRequest();
        updateRequest.setNombres("Nuevo Nombre");
        updateRequest.setApellidos("Nuevo Apellido");
        updateRequest.setCorreo("nuevo@example.com");
        updateRequest.setTelefono("3005555555");
        updateRequest.setDireccion("Nueva Dirección");
        updateRequest.setCargo("Nuevo Cargo");
        updateRequest.setDepartamento("Nuevo Departamento");

        when(empleadoRepository.save(any(Empleado.class)))
                .thenReturn(empleadoTest);

        // Act 2: Actualizar perfil
        ApiResponse updateResponse = perfilService.actualizarPerfil("test@example.com", updateRequest);
        assertTrue(updateResponse.isSuccess());

        // Act 3: Eliminar perfil
        ApiResponse deleteResponse = perfilService.eliminarPerfil("test@example.com");
        assertTrue(deleteResponse.isSuccess());

        // Assert
        verify(empleadoRepository, times(3)).findByUsuarioCorreo("test@example.com");
        verify(empleadoRepository, times(2)).save(any(Empleado.class));
    }
}
