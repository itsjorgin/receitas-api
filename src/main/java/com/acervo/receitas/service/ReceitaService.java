package com.acervo.receitas.service;

import com.acervo.receitas.exception.RecursoNaoEncontradoException;
import com.acervo.receitas.model.Receita;
import com.acervo.receitas.repository.ReceitaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReceitaService {

    private final ReceitaRepository repository;

    @Transactional
    public Receita cadastrar(Receita receita) {
        receita.setId(null); // garante que o identificador é gerado pelo banco
        return repository.save(receita);
    }

    @Transactional(readOnly = true)
    public List<Receita> listar() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Receita buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(id));
    }

    @Transactional
    public Receita atualizar(Long id, Receita dados) {
        Receita existente = buscarPorId(id);
        existente.setNomeReceita(dados.getNomeReceita());
        existente.setCategoria(dados.getCategoria());
        existente.setModoPreparo(dados.getModoPreparo());
        existente.setTempoPreparo(dados.getTempoPreparo());
        return repository.save(existente);
    }

    @Transactional
    public void excluir(Long id) {
        Receita existente = buscarPorId(id);
        repository.delete(existente);
    }
}
