package com.venta.animales.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.*;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Permite acceder a archivos de /uploads vía URL /uploads/*
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:uploads/");
    }
}