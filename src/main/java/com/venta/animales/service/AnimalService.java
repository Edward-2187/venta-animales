package com.venta.animales.service;

import com.venta.animales.entity.Animal;
import com.venta.animales.repository.AnimalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnimalService {

    @Autowired
    private AnimalRepository animalRepository;

    public List<Animal> listarTodos() {
        return animalRepository.findAll();
    }

    public Animal guardar(Animal animal) {
        return animalRepository.save(animal);
    }

    public Animal buscarPorId(Long id) {
        return animalRepository.findById(id).orElse(null);
    }

    public void eliminar(Long id) {
        animalRepository.deleteById(id);
    }
}