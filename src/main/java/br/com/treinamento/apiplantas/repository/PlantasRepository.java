package br.com.treinamento.apiplantas.repository;

import br.com.treinamento.apiplantas.model.Plantas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PlantasRepository extends JpaRepository<Plantas, Long> {

    // Query Method: O Spring gerará automaticamente o SQL filtrando pelo nome comum.
    // SQL gerado: SELECT * FROM tb_plantas WHERE nome_comum = ?
    List<Plantas> findByNomeComumIgnoreCase(String nomeComum);

    // Query Method Refatorado com ILIKE (Busca parcial e case-insensitive) // SQL gerado no Postgres: SELECT * FROM tb_plantas WHERE pnome_comum ILIKE ? // O Spring Boot injetará automaticamente os caracteres '%' antes e depois da String
    List<Plantas> findByNomeComumContainingIgnoreCase(String nomeComum);

}

