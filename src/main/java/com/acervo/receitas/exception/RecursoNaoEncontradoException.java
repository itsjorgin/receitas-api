package com.acervo.receitas.exception;

public class RecursoNaoEncontradoException extends RuntimeException {

    public RecursoNaoEncontradoException(Long id) {
        super("Receita não encontrada com o identificador " + id);
    }
}
