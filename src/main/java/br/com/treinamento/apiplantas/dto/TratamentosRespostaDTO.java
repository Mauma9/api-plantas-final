package br.com.treinamento.apiplantas.dto;

import java.math.BigDecimal;
import java.math.BigInteger;

public record TratamentosRespostaDTO(
        Long id,
        String descricao,
        BigDecimal custo,
        Long  id_planta,
        String nomeComum

) {
}
