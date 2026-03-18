package com.venta.animales.service;

import com.venta.animales.entity.Usuario;
import com.venta.animales.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Guardar usuario con encriptación de password
    public Usuario guardar(Usuario usuario) {
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        return usuarioRepository.save(usuario);
    }

    // Buscar por email (retorna Optional)
    public Optional<Usuario> buscarPorEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }

    // Obtener usuario por email, devuelve null si no existe
    public Usuario obtenerPorEmail(String email) {
        return usuarioRepository.findByEmail(email).orElse(null);
    }

    // Actualizar datos del usuario
    public Usuario actualizarUsuario(Usuario usuarioExistente, String nombre, String nuevaPassword, String imagen) {
        usuarioExistente.setNombre(nombre);

        if (nuevaPassword != null && !nuevaPassword.isBlank()) {
            usuarioExistente.setPassword(passwordEncoder.encode(nuevaPassword));
        }

        if (imagen != null && !imagen.isBlank()) {
            usuarioExistente.setImagen(imagen);
        }

        return usuarioRepository.save(usuarioExistente);
    }

    // Guardar sin encriptar (opcional)
    public Usuario guardarDirecto(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }
}