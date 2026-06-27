package br.com.treinamento.apiplantas.dto;

import java.math.BigDecimal;
import java.math.BigInteger;

public record TratamentosSalvarDTO(
        String descricao,
        BigDecimal custo,
        BigInteger  id_planta

) {}