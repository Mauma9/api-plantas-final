package br.com.treinamento.apiplantas.service;

import br.com.treinamento.apiplantas.dto.TratamentosRespostaDTO;
import br.com.treinamento.apiplantas.dto.TratamentosSalvarDTO;
import br.com.treinamento.apiplantas.model.Tratamentos;
import br.com.treinamento.apiplantas.model.Plantas;
import br.com.treinamento.apiplantas.repository.TratamentosRepository;
import br.com.treinamento.apiplantas.repository.PlantasRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TratamentosService {

    private final TratamentosRepository tratamentosRepository;
    private final PlantasRepository plantasRepository;

    // 1. Listar Todos
    public List<TratamentosRespostaDTO> listarTodos() {
        return tratamentosRepository.findAll().stream()
                .map(this::converterParaRespostaDTO)
                .toList();
    }

    // 2. Buscar por ID
    public TratamentosRespostaDTO buscarPorId(Long id) {
        Tratamentos tratamentos = tratamentosRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tratamento não encontrado. ID: " + id));
        return converterParaRespostaDTO(tratamentos);
    }

    // 3. Salvar (Onde ocorre a junção das duas tabelas através das chaves)
    @Transactional
    public TratamentosRespostaDTO salvar(TratamentosSalvarDTO dto) {
        // Regra de Negócio: Validação financeira básica
        if (dto.custo() == null || dto.custo().compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("O custo do tratamento deve ser estritamente maior que zero.");
        }

        // Junção: Buscamos a referência da plantas pai antes de salvar o filho
        Plantas plantas = plantasRepository.findById(dto.id_planta().longValue())
                .orElseThrow(() -> new RuntimeException("Não foi possível cadastrar o tratamentos. Plantas não encontrada com o ID: " + dto.id_planta().longValue()));

        Tratamentos tratamentos = new Tratamentos();
        tratamentos.setDescricao(dto.descricao());
        tratamentos.setCusto(dto.custo());
        tratamentos.setPlanta(plantas); // Amarra a chave estrangeira (FK)

        Tratamentos tratamentosSalvo = tratamentosRepository.save(tratamentos);
        return converterParaRespostaDTO(tratamentosSalvo);
    }

    // 4. Atualizar
    @Transactional
    public TratamentosRespostaDTO atualizar(Long id, TratamentosSalvarDTO dto) {
        Tratamentos tratamentos = tratamentosRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tratamentos não encontrado para atualização. ID: " + id));

        Plantas plantas = plantasRepository.findById(dto.id_planta().longValue())
                .orElseThrow(() -> new RuntimeException("Plantas informada não existe. ID: " + dto.id_planta().longValue()));

        tratamentos.setDescricao(dto.descricao());
        tratamentos.setCusto(dto.custo());
        tratamentos.setPlanta(plantas);

        Tratamentos tratamentosAtualizado = tratamentosRepository.save(tratamentos);
        return converterParaRespostaDTO(tratamentosAtualizado);
    }

    // 5. Excluir
    @Transactional
    public void excluir(Long id) {
        if (!tratamentosRepository.existsById(id)) {
            throw new RuntimeException("Não é possível excluir. Tratamentos não encontrado. ID: " + id);
        }
        tratamentosRepository.deleteById(id);
    }

    // Métodos Auxiliares de Conversão e Achatamento (Flattening)
    private TratamentosRespostaDTO converterParaRespostaDTO(Tratamentos tratamentos) {
        return new TratamentosRespostaDTO(
                tratamentos.getId(),
                tratamentos.getDescricao(),
                tratamentos.getCusto(),
                tratamentos.getPlanta().getId(),
                tratamentos.getPlanta().getNomeComum() // Evita o objeto aninhado enviando apenas a String para o JSON final
        );
    }
}
