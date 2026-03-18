package com.venta.animales.controller;

import com.venta.animales.entity.Usuario;
import com.venta.animales.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/perfil")
    public String mostrarPerfil(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        Usuario usuario = usuarioService.buscarPorEmail(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        model.addAttribute("usuario", usuario);
        return "perfil";
    }

    @PostMapping("/perfil/editar")
    public String editarPerfil(@ModelAttribute Usuario usuario,
                               @RequestParam("imagenFile") MultipartFile imagenFile) {

        Usuario usuarioExistente = usuarioService.obtenerPorEmail(usuario.getEmail());
        if (usuarioExistente == null) throw new RuntimeException("Usuario no encontrado");

        usuarioService.actualizarUsuario(
                usuarioExistente,
                usuario.getNombre(),
                usuario.getPassword(), // si quieres nueva password
                imagenFile.getOriginalFilename()
        );

        return "redirect:/perfil";
    }
}