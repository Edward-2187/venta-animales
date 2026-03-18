package com.venta.animales.service;

import com.venta.animales.entity.Envio;
import com.venta.animales.repository.EnvioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EnvioService {

    @Autowired
    private EnvioRepository envioRepository;

    public Envio guardar(Envio envio) {
        return envioRepository.save(envio);
    }
}
