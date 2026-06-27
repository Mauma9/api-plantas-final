package br.com.treinamento.apiplantas.dto;

import java.math.BigDecimal;

public record PlantasRespostaDTO(
        Long id,
        String nome_comum,
        String nome_cientifico
) {}
