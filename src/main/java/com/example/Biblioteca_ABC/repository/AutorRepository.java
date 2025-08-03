package com.example.Biblioteca_ABC.repository;

import com.example.Biblioteca_ABC.model.Autor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class AutorRepository {

    private final List<Autor> autores= new ArrayList<>();
    private final AtomicInteger atomicInteger = new AtomicInteger(10);

    public List<Autor> getAutores(){
        return autores;
    }

    public Autor getAutor(Integer id){
        for(Autor autor : autores){
            if (autor.getId().equals(id)){
                return autor;
            }
        }
        return null;
    }

    public Autor saveAutor(Autor autor){
        atomicInteger.incrementAndGet();
        autor.setId(atomicInteger.get());
        autores.add(autor);
        return autor;
    }

    public Autor updateAutor(Autor autorUpdate, Integer id){
        Autor autor = getAutor(id);

        if(autorUpdate.getCpf() != null && !autorUpdate.getCpf().isBlank()){
            autor.setCpf(autorUpdate.getCpf());
        }
        if(autorUpdate.getNome() != null && !autorUpdate.getNome().isBlank()){
            autor.setNome(autorUpdate.getNome());
        }
        if(autorUpdate.getIdade() != null){
            autor.setIdade(autorUpdate.getIdade());
        }
        return autor;
    }

    public boolean deleteAutor(Integer id){
        Autor autor = getAutor(id);
        if(autor == null){
            return false;
        }
        autores.remove(autor);
        return true;
    }

}
