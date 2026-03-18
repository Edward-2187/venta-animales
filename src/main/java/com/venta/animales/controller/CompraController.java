package com.venta.animales.controller;

import com.venta.animales.entity.Animal;
import com.venta.animales.entity.Compra;
import com.venta.animales.entity.Usuario;
import com.venta.animales.service.AnimalService;
import com.venta.animales.service.CompraService;
import com.venta.animales.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CompraController {

    @Autowired
    private AnimalService animalService;

    @Autowired
    private CompraService compraService;

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/compra/{id}")
    public String mostrarCompra(@PathVariable Long id,
                                @AuthenticationPrincipal UserDetails userDetails,
                                Model model) {

        Animal animal = animalService.buscarPorId(id);
        Usuario usuario = usuarioService.obtenerPorEmail(userDetails.getUsername());

        Compra compra = new Compra();
        compra.setAnimal(animal);
        compra.setUsuario(usuario);

        // Asignar campos obligatorios
        compra.setNombreComprador(usuario.getNombre());
        compra.setDireccion(usuario.getDireccion());

        model.addAttribute("animal", animal);
        model.addAttribute("compra", compra);

        return "compra"; // Thymeleaf o JSP
    }

    @PostMapping("/compra/guardar")
    public String guardarCompra(@ModelAttribute Compra compra,
                                @AuthenticationPrincipal UserDetails userDetails) {

        Usuario usuario = usuarioService.obtenerPorEmail(userDetails.getUsername());
        compra.setUsuario(usuario);

        // Asignar campos obligatorios si vienen vacíos
        if (compra.getNombreComprador() == null || compra.getNombreComprador().isEmpty()) {
            compra.setNombreComprador(usuario.getNombre());
        }
        if (compra.getDireccion() == null || compra.getDireccion().isEmpty()) {
            compra.setDireccion(usuario.getDireccion() != null ? usuario.getDireccion() : "Direccion por defecto");
        }

        compraService.guardar(compra);

        if ("Envio".equalsIgnoreCase(compra.getTipoEntrega())) {
            return "redirect:/envio";
        }

        return "redirect:/home";
    }
}