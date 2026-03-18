package com.venta.animales.controller;

import com.venta.animales.entity.Animal;
import com.venta.animales.entity.Usuario;
import com.venta.animales.service.AnimalService;
import com.venta.animales.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Controller
public class AnimalController {

    @Autowired
    private AnimalService animalService;

    @Autowired
    private UsuarioService usuarioService;

    private final String uploadDir = System.getProperty("user.dir") + "/uploads/";

    @GetMapping("/subir")
    public String mostrarFormulario(Model model) {
        model.addAttribute("animal", new Animal());
        return "subir";
    }

    @PostMapping("/subir")
    public String guardarAnimal(@ModelAttribute Animal animal,
                                @RequestParam("imagenFile") MultipartFile imagenFile,
                                @AuthenticationPrincipal UserDetails userDetails) {

        // Usar obtenerPorEmail() para evitar Optional<Usuario>
        Usuario usuario = usuarioService.obtenerPorEmail(userDetails.getUsername());
        if (usuario == null) {
            // Manejo de usuario no encontrado
            return "redirect:/login";
        }
        animal.setUsuario(usuario);

        if (imagenFile != null && !imagenFile.isEmpty()) {
            try {
                File directorio = new File(uploadDir);
                if (!directorio.exists()) {
                    directorio.mkdirs();
                }

                String nombreArchivo = UUID.randomUUID() + "_" + imagenFile.getOriginalFilename();
                File destino = new File(uploadDir + nombreArchivo);
                imagenFile.transferTo(destino);

                animal.setImagen(nombreArchivo);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        animalService.guardar(animal);
        return "redirect:/home";
    }

    @PostMapping("/animal/eliminar/{id}")
    public String eliminarAnimal(@PathVariable Long id) {
        animalService.eliminar(id);
        return "redirect:/home";
    }
}