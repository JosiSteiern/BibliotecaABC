package com.example.Biblioteca_ABC.service;

import com.example.Biblioteca_ABC.model.Autor;
import com.example.Biblioteca_ABC.repository.AutorRepository;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AutorService {

    private final AutorRepository autorRepository;

    public List<Autor> findAll(){
        return autorRepository.getAutores();
    }

    public Autor findById(Integer id){
        return autorRepository.getAutor(id);
    }

    public Autor save(Autor autor){
        return autorRepository.saveAutor(autor);
    }

    public Autor update(Autor autor, Integer id){
        return autorRepository.updateAutor(autor, id);
    }

    public boolean delete(Integer id){
        return autorRepository.deleteAutor(id);
    }
}
