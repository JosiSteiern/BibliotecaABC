package com.example.Biblioteca_ABC.repository;

import com.example.Biblioteca_ABC.model.Livro;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class LivroRepository {

    private final List<Livro> livros = new ArrayList<>();
    private final AtomicInteger atomicInteger = new AtomicInteger(10);

    public List<Livro> getLivros(){
        return livros;
    }

    public Livro getLivro(Integer id){
        for(Livro livro : livros){
            if (livro.getId().equals(id)){
                return livro;
            }
        }
        return null;
    }

    public Livro saveLivro(Livro livro){
        atomicInteger.incrementAndGet();
        livro.setId(atomicInteger.get());
        livros.add(livro);
        return livro;
    }

    public Livro updateLivro(Livro livroUpdate, Integer id){
        Livro livro = getLivro(id);

        if(livroUpdate.getIssn() != null && !livroUpdate.getIssn().isBlank()){
            livro.setIssn(livroUpdate.getIssn());
        }
        if(livroUpdate.getTitulo() != null && !livroUpdate.getTitulo().isBlank()){
            livro.setIssn(livroUpdate.getTitulo());
        }
        if(livroUpdate.getSinopse() != null && !livroUpdate.getSinopse().isBlank()){
            livro.setSinopse(livroUpdate.getSinopse());
        }
        if(livroUpdate.getAno() != null){
            livro.setAno(livroUpdate.getAno());
        }
        if(livroUpdate.getNumPaginas() != null){
            livro.setNumPaginas(livroUpdate.getNumPaginas());
        }
        return livro;
    }

    public boolean deleteLivro(Integer id){
        Livro livro = getLivro(id);
        if(livro == null){
            return false;
        }
        livros.remove(livro);
        return  true;
    }
}
