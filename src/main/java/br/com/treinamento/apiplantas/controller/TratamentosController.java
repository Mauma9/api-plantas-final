package br.com.treinamento.apiplantas.controller;

import br.com.treinamento.apiplantas.dto.TratamentosRespostaDTO;
import br.com.treinamento.apiplantas.dto.TratamentosSalvarDTO;
import br.com.treinamento.apiplantas.service.TratamentosService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;


import java.util.List;

@RestController
@RequestMapping("/api/tratamentoss")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class TratamentosController {

    private final TratamentosService tratamentosService;

    // 1. GET - Listar todos os tratamentoss de veículos
    @GetMapping
    public ResponseEntity<List<TratamentosRespostaDTO>> listarTodos() {
        List<TratamentosRespostaDTO> lista = tratamentosService.listarTodos();
        return ResponseEntity.ok(lista); // Retorna HTTP 200 OK
    }

    // 2. GET - Buscar um tratamentos de veículo por ID específico
    @GetMapping("/{id}")
    public ResponseEntity<TratamentosRespostaDTO> buscarPorId(@PathVariable Long id) {
        TratamentosRespostaDTO dto = tratamentosService.buscarPorId(id);
        return ResponseEntity.ok(dto); // Retorna HTTP 200 OK
    }

    // 3. POST - Cadastrar um novo tratamentos associado a uma montadora
    @PostMapping
    public ResponseEntity<TratamentosRespostaDTO> salvar(@RequestBody TratamentosSalvarDTO dto) {
        TratamentosRespostaDTO novoTratamentos = tratamentosService.salvar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoTratamentos); // Retorna HTTP 201 Created
    }

    // 4. PUT - Atualizar os dados de um tratamentos de veículo existente
    @PutMapping("/{id}")
    public ResponseEntity<TratamentosRespostaDTO> atualizar(@PathVariable Long id, @RequestBody TratamentosSalvarDTO dto) {
        TratamentosRespostaDTO tratamentosAtualizado = tratamentosService.atualizar(id, dto);
        return ResponseEntity.ok(tratamentosAtualizado); // Retorna HTTP 200 OK
    }

    // 5. DELETE - Remover um tratamentos de veículo do sistema
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        tratamentosService.excluir(id);
        return ResponseEntity.noContent().build(); // Retorna HTTP 204 No Content
    }
}

