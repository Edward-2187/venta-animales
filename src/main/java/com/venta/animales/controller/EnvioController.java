package com.venta.animales.controller;

import com.venta.animales.entity.Envio;
import com.venta.animales.service.EnvioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class EnvioController {

    @Autowired
    private EnvioService envioService;

    @GetMapping("/envio")
    public String mostrarEnvio(Model model) {
        model.addAttribute("envio", new Envio());
        return "envio";
    }

    @PostMapping("/envio")
    public String guardarEnvio(@ModelAttribute Envio envio, Model model) {
        envioService.guardar(envio);
        model.addAttribute("mensaje", "Compra y envío registrados correctamente");
        model.addAttribute("envio", new Envio());
        return "envio";
    }
}