package com.acervo.receitas.controller;

import com.acervo.receitas.model.Receita;
import com.acervo.receitas.service.ReceitaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/receitas")
@RequiredArgsConstructor
@Tag(name = "Receitas", description = "CRUD do acervo de receitas culinárias")
public class ReceitaController {

    private final ReceitaService service;

    @PostMapping
    @Operation(summary = "Cadastrar receita")
    public ResponseEntity<Receita> cadastrar(@Valid @RequestBody Receita receita) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.cadastrar(receita));
    }

    @GetMapping
    @Operation(summary = "Listar todas as receitas")
    public ResponseEntity<List<Receita>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consultar receita pelo identificador")
    public ResponseEntity<Receita> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar receita pelo identificador")
    public ResponseEntity<Receita> atualizar(@PathVariable Long id, @Valid @RequestBody Receita receita) {
        return ResponseEntity.ok(service.atualizar(id, receita));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Excluir receita pelo identificador")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
