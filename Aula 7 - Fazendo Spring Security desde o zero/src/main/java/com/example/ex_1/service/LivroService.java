package com.example.ex_1.service;

import com.example.ex_1.exception.ResourceNotFound;
import com.example.ex_1.model.Livro;
import com.example.ex_1.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LivroService {
    @Autowired
    private LivroRepository repository;

    public List<Livro> listarTodos() {
        return repository.findAll();
    }

    public Livro listarPorId(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFound("Erro: Livro não encontrado!"));
    }

    public Livro cadastrar(Livro livro) {
        return repository.save(livro);
    }

    public void deletar(Long id){
        repository.deleteById(id);
    }

    public Livro atualizar(Long id, Livro livro) {
        Livro antigo = listarPorId(id);

        antigo.setTitulo(livro.getTitulo());
        antigo.setAutor(livro.getAutor());
        antigo.setAnoPublicacao(livro.getAnoPublicacao());

        return repository.save(antigo);
    }
}