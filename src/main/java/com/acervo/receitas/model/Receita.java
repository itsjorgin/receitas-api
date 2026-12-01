package com.acervo.receitas.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "receitas")
@Getter
@Setter
@NoArgsConstructor
public class Receita {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @Schema(accessMode = Schema.AccessMode.READ_ONLY, example = "1")
    private Long id;

    @NotBlank(message = "O nome da receita é obrigatório")
    @Size(max = 150, message = "O nome da receita deve ter no máximo 150 caracteres")
    @Column(name = "nome_receita", nullable = false, length = 150)
    @Schema(example = "Bolo de cenoura")
    private String nomeReceita;

    @NotBlank(message = "A categoria é obrigatória")
    @Size(max = 100, message = "A categoria deve ter no máximo 100 caracteres")
    @Column(nullable = false, length = 100)
    @Schema(example = "Sobremesa")
    private String categoria;

    @NotBlank(message = "O modo de preparo é obrigatório")
    @Size(max = 5000, message = "O modo de preparo deve ter no máximo 5000 caracteres")
    @Column(name = "modo_preparo", nullable = false, columnDefinition = "TEXT")
    @Schema(example = "Bata no liquidificador as cenouras, os ovos e o óleo. Misture com os secos e asse por 40 minutos.")
    private String modoPreparo;

    @NotNull(message = "O tempo de preparo é obrigatório")
    @Min(value = 1, message = "O tempo de preparo deve ser um número inteiro maior que zero")
    @Column(name = "tempo_preparo_minutos", nullable = false)
    @Schema(example = "60", description = "Tempo de preparo em minutos")
    private Integer tempoPreparo;
}
