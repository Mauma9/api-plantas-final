package br.com.treinamento.apiplantas.dto;

public record AutenticacaoResDTO(
        String token,
        String tipo,      // Geralmente preenchido com "Bearer"
        Long expiracaoEm  // Tempo em milissegundos ou segundos para expirar
) {}
