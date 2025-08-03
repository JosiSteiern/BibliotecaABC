package com.example.Biblioteca_ABC.repository;

import com.example.Biblioteca_ABC.model.Editora;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class EditoraRepository {

    private final List<Editora> editoras = new ArrayList<>();
    private final AtomicInteger atomicInteger = new AtomicInteger(10);

    public List<Editora> getEditoras(){
        return editoras;
    }

    public Editora getEditora(Integer id){
        for(Editora editora : editoras){
            if (editora.getId().equals(id)){
                return editora;
            }
        }
        return null;
    }

    public Editora saveEditora(Editora editora){
        atomicInteger.incrementAndGet();
        editora.setId(atomicInteger.get());
        editoras.add(editora);
        return editora;
    }

    public Editora updateEditora(Editora editoraUpdate, Integer id){
        Editora editora = getEditora(id);

        if(editoraUpdate.getNome() != null && !editoraUpdate.getNome().isBlank()){
            editora.setNome(editoraUpdate.getNome());
        }
        if(editoraUpdate.getEndereco() != null && !editoraUpdate.getEndereco().isBlank()){
            editora.setEndereco(editoraUpdate.getEndereco());
        }
        if(editoraUpdate.getTelefone() != null && !editoraUpdate.getTelefone().isBlank()){
            editora.setTelefone(editoraUpdate.getTelefone());
        }
        return editora;
    }

    public boolean deleteEditora(Integer id){
        Editora editora = getEditora(id);
        if (editora == null){
            return false;
        }
        editoras.remove(editora);
        return false;
    }
}
