package com.venta.animales.service;

import com.venta.animales.entity.Compra;
import com.venta.animales.repository.CompraRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CompraService {

    @Autowired
    private CompraRepository compraRepository;

    public Compra guardar(Compra compra) {
        return compraRepository.save(compra);
    }
}
