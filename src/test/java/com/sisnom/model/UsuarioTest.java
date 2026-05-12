package com.sisnom.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class UsuarioTest{

    private Usuario usuario;

    @BeforeEach
    void setUp() {
        usuario = new Usuario();
    }

    @Test
    void testUsuarioCreation() {
        // Arrange & Act
        usuario.setIdUsuario(1);
        usuario.setNombreUsuario("testuser");
        usuario.setCorreo("test@example.com");
        usuario.setContrasena("password123");
        usuario.setRol(Usuario.Rol.empleado);

        // Assert
        assertEquals(1, usuario.getIdUsuario());
        assertEquals("testuser", usuario.getNombreUsuario());
        assertEquals("test@example.com", usuario.getCorreo());
        assertEquals("password123", usuario.getContrasena());
        assertEquals(Usuario.Rol.empleado, usuario.getRol());
    }

    @Test
    void testUsuarioRoles() {
        // Assert todas las roles existen
        assertNotNull(Usuario.Rol.admin);
        assertNotNull(Usuario.Rol.empleado);
        assertNotNull(Usuario.Rol.contador);
        assertNotNull(Usuario.Rol.recursos_humanos);
    }

    @Test
    void testUsuarioSettersAndGetters() {
        // Act
        usuario.setIdUsuario(5);
        usuario.setNombreUsuario("newuser");
        usuario.setCorreo("new@example.com");
        usuario.setContrasena("newpass");
        usuario.setRol(Usuario.Rol.admin);

        // Assert
        assertEquals(5, usuario.getIdUsuario());
        assertEquals("newuser", usuario.getNombreUsuario());
        assertEquals("new@example.com", usuario.getCorreo());
        assertEquals("newpass", usuario.getContrasena());
        assertEquals(Usuario.Rol.admin, usuario.getRol());
    }

    @Test
    void testUsuarioWithDifferentRoles() {
        // Test admin
        usuario.setRol(Usuario.Rol.admin);
        assertEquals(Usuario.Rol.admin, usuario.getRol());

        // Test contador
        usuario.setRol(Usuario.Rol.contador);
        assertEquals(Usuario.Rol.contador, usuario.getRol());

        // Test recursos_humanos
        usuario.setRol(Usuario.Rol.recursos_humanos);
        assertEquals(Usuario.Rol.recursos_humanos, usuario.getRol());

        // Test empleado
        usuario.setRol(Usuario.Rol.empleado);
        assertEquals(Usuario.Rol.empleado, usuario.getRol());
    }
}
