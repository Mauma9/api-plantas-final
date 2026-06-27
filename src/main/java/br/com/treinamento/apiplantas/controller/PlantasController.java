package br.com.treinamento.apiplantas.controller;

import br.com.treinamento.apiplantas.dto.PlantasRespostaDTO;
import br.com.treinamento.apiplantas.dto.PlantasSalvarDTO;
import br.com.treinamento.apiplantas.service.PlantasService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

import java.util.List;

@RestController
@RequestMapping("/api/plantas")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class PlantasController {

    private final PlantasService plantasService;

    // 1. GET - Listar todas as plantass
    @GetMapping
    public ResponseEntity<List<PlantasRespostaDTO>> listarTodas() {
        List<PlantasRespostaDTO> lista = plantasService.listarTodas();
        return ResponseEntity.ok(lista); // Retorna HTTP 200 OK
    }

    // 2. GET - Buscar uma plantas por ID específico
    @GetMapping("/{id}")
    public ResponseEntity<PlantasRespostaDTO> buscarPorId(@PathVariable Long id) {
        PlantasRespostaDTO dto = plantasService.buscarPorId(id);
        return ResponseEntity.ok(dto); // Retorna HTTP 200 OK
    }

    // 3. GET - Filtrar plantass por país de origem (Usando Query Param)
    // Exemplo de chamada: GET /api/plantass/filtro?pais=Alemanha
    @GetMapping("/filtro")
    public ResponseEntity<List<PlantasRespostaDTO>> buscarPorNomeComum(@RequestParam String nomeComum) {
        List<PlantasRespostaDTO> lista = plantasService.buscarPorNomeComum(nomeComum);
        return ResponseEntity.ok(lista); // Retorna HTTP 200 OK
    }

    // 4. POST - Cadastrar uma nova plantas
    @PostMapping
    public ResponseEntity<PlantasRespostaDTO> salvar(@RequestBody PlantasSalvarDTO dto) {
        PlantasRespostaDTO novaPlantas = plantasService.salvar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaPlantas); // Retorna HTTP 201 Created
    }

    // 5. PUT - Atualizar os dados de uma plantas existente
    @PutMapping("/{id}")
    public ResponseEntity<PlantasRespostaDTO> atualizar(@PathVariable Long id, @RequestBody PlantasSalvarDTO dto) {
        PlantasRespostaDTO plantasAtualizada = plantasService.atualizar(id, dto);
        return ResponseEntity.ok(plantasAtualizada); // Retorna HTTP 200 OK
    }

    // 6. DELETE - Remover uma plantas do sistema
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        plantasService.excluir(id);
        return ResponseEntity.noContent().build(); // Retorna HTTP 204 No Content
    }
}
