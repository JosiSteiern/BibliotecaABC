package com.example.Biblioteca_ABC.service;

import com.example.Biblioteca_ABC.model.Autor;
import com.example.Biblioteca_ABC.model.Livro;
import com.example.Biblioteca_ABC.repository.AutorRepository;
import com.example.Biblioteca_ABC.repository.LivroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LivroService {

    private final LivroRepository livroRepository;

    public List<Livro> findAll(){
        return livroRepository.getLivros();
    }

    public Livro findById(Integer id){
        return livroRepository.getLivro(id);
    }

    public Livro save(Livro livro){
        return livroRepository.saveLivro(livro);
    }

    public Livro update(Livro livro, Integer id){
        return livroRepository.updateLivro(livro, id);
    }

    public boolean delete(Integer id){
        return livroRepository.deleteLivro(id);
    }
}
