package com.example.Biblioteca_ABC.repository;

import com.example.Biblioteca_ABC.model.Biblioteca;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class BibliotecaRepository {

    private final List<Biblioteca> bibliotecas = new ArrayList<>();
    private AtomicInteger atomicInteger = new AtomicInteger(10);

    public List<Biblioteca> getBibliotecas(){
        return bibliotecas;
    }

    public Biblioteca getBiblioteca(Integer id){
        for(Biblioteca biblioteca : bibliotecas){
            if (biblioteca.getId().equals(id)){
                return biblioteca;
            }
        }
        return null;
    }

    public Biblioteca saveBiblioteca(Biblioteca biblioteca){
        atomicInteger.incrementAndGet();
        biblioteca.setId(atomicInteger.get());
        bibliotecas.add(biblioteca);
        return biblioteca;
    }

    public Biblioteca updateBiblioteca(Biblioteca bibliotecaUpdate, Integer id){
        Biblioteca biblioteca = getBiblioteca(id);

        if(bibliotecaUpdate.getNome() != null && !bibliotecaUpdate.getNome().isBlank()){
            biblioteca.setNome(bibliotecaUpdate.getNome());
        }
        if(bibliotecaUpdate.getTelefone() != null && !bibliotecaUpdate.getTelefone().isBlank()){
            biblioteca.setNome(bibliotecaUpdate.getNome());
        }
        return biblioteca;
    }

    public boolean deleteBiblioteca(Integer id){
        Biblioteca biblioteca = getBiblioteca(id);
        if (biblioteca == null){
            return false;
        }
        bibliotecas.remove(biblioteca);
        return true;
    }
}
