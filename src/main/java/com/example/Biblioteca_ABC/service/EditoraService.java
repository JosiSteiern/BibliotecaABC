package com.example.Biblioteca_ABC.service;

import com.example.Biblioteca_ABC.model.Autor;
import com.example.Biblioteca_ABC.model.Editora;
import com.example.Biblioteca_ABC.repository.AutorRepository;
import com.example.Biblioteca_ABC.repository.EditoraRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EditoraService {

    private final EditoraRepository editoraRepository;

    public List<Editora> findAll(){
        return editoraRepository.getEditoras();
    }

    public Editora findById(Integer id){
        return editoraRepository.getEditora(id);
    }

    public Editora save(Editora editora){
        return editoraRepository.saveEditora(editora);
    }

    public Editora update(Editora editora, Integer id){
        return editoraRepository.updateEditora(editora, id);
    }

    public boolean delete(Integer id){
        return editoraRepository.deleteEditora(id);
    }
}
