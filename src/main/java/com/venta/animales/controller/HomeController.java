package com.venta.animales.controller;

import com.venta.animales.entity.Usuario;
import com.venta.animales.service.AnimalService;
import com.venta.animales.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired
    private AnimalService animalService;

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/home")
    public String home(Model model, @AuthenticationPrincipal UserDetails userDetails) {
        model.addAttribute("animales", animalService.listarTodos());

        if (userDetails != null) {
            Usuario usuario = usuarioService.obtenerPorEmail(userDetails.getUsername()); // ✅ método que devuelve Usuario
            model.addAttribute("usuario", usuario);
        }

        return "home";
    }
}