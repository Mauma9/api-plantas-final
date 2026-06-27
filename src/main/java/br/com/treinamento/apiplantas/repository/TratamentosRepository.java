package br.com.treinamento.apiplantas.repository;

import br.com.treinamento.apiplantas.model.Tratamentos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.util.List;

@Repository
public interface TratamentosRepository extends JpaRepository<Tratamentos, Long> {

    // Query Method: Busca todos os tratamentoss associados a um ID de montadora específico.
    // SQL gerado: SELECT * FROM tb_tratamentos WHERE id_plantas = ?
    List<Tratamentos> findByPlantaId(Long id);

    // Query Method Avançado: Busca veículos com valores menores ou iguais ao parâmetro informado.
    // SQL gerado: SELECT * FROM tb_tratamentos WHERE custo <= ?
    List<Tratamentos> findByCustoLessThanEqual(BigDecimal custoMaximo);
}