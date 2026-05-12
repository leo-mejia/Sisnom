package com.sisnom.service;

import com.sisnom.dto.*;
import com.sisnom.model.Empleado;
import com.sisnom.model.Usuario;
import com.sisnom.repository.EmpleadoRepository;
import com.sisnom.repository.UsuarioRepository;
import com.sisnom.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Optional;
import java.util.Random;

@Service
public class AuthService {

    @Autowired private UsuarioRepository usuarioRepository;
    @Autowired private EmpleadoRepository empleadoRepository;
    @Autowired private JwtUtil jwtUtil;
    @Autowired private PasswordEncoder passwordEncoder;

    public LoginResponse login(LoginRequest request) {
        String correo = request.getEmail().trim().toLowerCase();
        Optional<Usuario> optUsuario = usuarioRepository.findByCorreo(correo);

        if (optUsuario.isEmpty()) {
            return new LoginResponse(null, null, null, "Credenciales incorrectas");
        }

        Usuario usuario = optUsuario.get();

        // Soporte para texto plano (BD legada) y bcrypt
        boolean passwordOk = passwordEncoder.matches(request.getPassword(), usuario.getContrasena())
                || request.getPassword().equals(usuario.getContrasena());

        if (!passwordOk) {
            return new LoginResponse(null, null, null, "Credenciales incorrectas");
        }

        if (usuario.getRol() == Usuario.Rol.empleado) {
            Optional<Empleado> empleado = empleadoRepository.findByUsuarioCorreo(correo);
            if (empleado.isEmpty() || empleado.get().getEstado() == Empleado.Estado.inactivo) {
                return new LoginResponse(null, null, null, "Empleado inactivo");
            }
        }

        String token = jwtUtil.generateToken(correo, usuario.getRol().name());
        return new LoginResponse(token, usuario.getRol().name(), correo, "Login exitoso");
    }

    @Transactional
    public ApiResponse registro(RegistroRequest request) {
        String correo = request.getEmail().trim().toLowerCase();

        if (usuarioRepository.existsByCorreo(correo)) {
            return new ApiResponse(false, "El correo ya esta registrado");
        }

        String primerNombre = request.getNombres().split(" ")[0].toLowerCase();
        String nombreUsuario = primerNombre + (new Random().nextInt(900) + 100);

        Usuario usuario = new Usuario();
        usuario.setNombreUsuario(nombreUsuario);
        usuario.setCorreo(correo);
        usuario.setContrasena(passwordEncoder.encode(request.getPassword()));

        try {
            usuario.setRol(Usuario.Rol.valueOf(request.getRol()));
        } catch (IllegalArgumentException e) {
            return new ApiResponse(false, "Rol invalido: " + request.getRol());
        }

Usuario usuarioGuardado = usuarioRepository.save(usuario);

        Empleado empleado = new Empleado();
        empleado.setUsuario(usuarioGuardado);
        empleado.setNombres(request.getNombres());
        empleado.setApellidos(request.getApellidos());
        empleado.setCorreoPersonal(correo);
        
        // Generate defaults for required fields (tipo_doc and numero_doc)
        // These are required by database NOT NULL constraints
        String tipoDoc = request.getTipoDoc();
        String numeroDoc = request.getNumeroDoc();
        
        if (tipoDoc != null && !tipoDoc.isEmpty()) {
            try { empleado.setTipoDocumento(Empleado.TipoDocumento.valueOf(tipoDoc)); }
            catch (IllegalArgumentException e) {
                // Default to CC if invalid
                empleado.setTipoDocumento(Empleado.TipoDocumento.CC);
            }
        } else {
            empleado.setTipoDocumento(Empleado.TipoDocumento.CC);
        }
        
        if (numeroDoc != null && !numeroDoc.isEmpty()) {
            empleado.setNumeroDocumento(numeroDoc);
        } else {
            // Generate unique document number from timestamp + random
            long timestamp = System.currentTimeMillis() % 100000000;
            empleado.setNumeroDocumento("DOC" + timestamp);
        }
        
        // Optional fields (provide defaults if not sent)
        String telefono = request.getTelefono();
        empleado.setTelefono(telefono != null && !telefono.isEmpty() ? telefono : "3000000000");
        
        String direccion = request.getDireccion();
        empleado.setDireccion(direccion != null && !direccion.isEmpty() ? direccion : "No registrada");
        
        String cargo = request.getCargo();
        empleado.setCargo(cargo != null && !cargo.isEmpty() ? cargo : "Sin asignar");
        
        String departamento = request.getDepartamento();
        empleado.setDepartamento(departamento != null && !departamento.isEmpty() ? departamento : "General");
        
        if (request.getFechaInicio() != null && !request.getFechaInicio().isEmpty()) {
            empleado.setFechaInicio(LocalDate.parse(request.getFechaInicio()));
        } else {
            empleado.setFechaInicio(LocalDate.now());
        }

        empleadoRepository.save(empleado);
        return new ApiResponse(true, "Registro exitoso. Usuario: " + nombreUsuario);
    }
}
