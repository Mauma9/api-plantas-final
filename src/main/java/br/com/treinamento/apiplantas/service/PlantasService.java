package br.com.treinamento.apiplantas.service;

import br.com.treinamento.apiplantas.dto.PlantasRespostaDTO;
import br.com.treinamento.apiplantas.dto.PlantasSalvarDTO;
import br.com.treinamento.apiplantas.model.Plantas;
import br.com.treinamento.apiplantas.repository.PlantasRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PlantasService {

    private final PlantasRepository plantasRepository;

    // 1. Listar Todas
    public List<PlantasRespostaDTO> listarTodas() {
        return plantasRepository.findAll().stream()
                .map(this::converterParaRespostaDTO)
                .toList();
    }

    // 2. Buscar por ID
    public PlantasRespostaDTO buscarPorId(Long id) {
        Plantas plantas = plantasRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plantas não encontrada com o ID: " + id));
        return converterParaRespostaDTO(plantas);
    }

    // 3. Buscar por País (Usando o Query Method com ILIKE do Repositório)
    public List<PlantasRespostaDTO> buscarPorNomeComum(String nomeComum) {
        return plantasRepository.findByNomeComumContainingIgnoreCase(nomeComum).stream()
                .map(this::converterParaRespostaDTO)
                .toList();
    }

    // 4. Salvar / Cadastrar
    @Transactional
    public PlantasRespostaDTO salvar(PlantasSalvarDTO dto) {
        Plantas plantas = new Plantas();
        plantas.setNomeComum(dto.nome_comum());
        plantas.setNomeCientifico(dto.nome_cientifico());

        Plantas plantasSalva = plantasRepository.save(plantas);
        return converterParaRespostaDTO(plantasSalva);
    }

    // 5. Atualizar Existing
    @Transactional
    public PlantasRespostaDTO atualizar(Long id, PlantasSalvarDTO dto) {
        Plantas plantas = plantasRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plantas não encontrada para atualização. ID: " + id));

        plantas.setNomeComum(dto.nome_comum());
        plantas.setNomeCientifico(dto.nome_cientifico());

        Plantas plantasAtualizada = plantasRepository.save(plantas);
        return converterParaRespostaDTO(plantasAtualizada);
    }

    // 6. Excluir
    @Transactional
    public void excluir(Long id) {
        if (!plantasRepository.existsById(id)) {
            throw new RuntimeException("Não é possível excluir. Planta não encontrada. ID: " + id);
        }
        plantasRepository.deleteById(id);
    }

    // Métodos Auxiliares de Conversão (Mapper manual para fins didáticos)
    private PlantasRespostaDTO converterParaRespostaDTO(Plantas plantas) {
        return new PlantasRespostaDTO(
                plantas.getId(),
                plantas.getNomeComum(),
                plantas.getNomeCientifico()
        );
    }
}

