package com.example.Biblioteca_ABC.service;

import com.example.Biblioteca_ABC.model.Biblioteca;
import com.example.Biblioteca_ABC.repository.BibliotecaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BibliotecaService {

    private final BibliotecaRepository bibliotecaRepository;

    public List<Biblioteca> findAll(){
        return bibliotecaRepository.getBibliotecas();
    }

    public Biblioteca findById(Integer id){
        return bibliotecaRepository.getBiblioteca(id);
    }

    public Biblioteca save(Biblioteca biblioteca){
        return bibliotecaRepository.saveBiblioteca(biblioteca);
    }

    public Biblioteca update(Biblioteca biblioteca, Integer id){
        return bibliotecaRepository.updateBiblioteca(biblioteca, id);
    }

    public boolean delete(Integer id){
        return bibliotecaRepository.deleteBiblioteca(id);
    }
}
