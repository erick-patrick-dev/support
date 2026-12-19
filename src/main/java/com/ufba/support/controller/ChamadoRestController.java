package com.ufba.support.controller;

import com.ufba.support.dto.ChamadoRequestDTO;
import com.ufba.support.dto.ChamadoResponseDTO;
import com.ufba.support.service.ChamadoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/chamados")
public class ChamadoRestController {

    private final ChamadoService chamadoService;

    public ChamadoRestController(ChamadoService chamadoService) {
        this.chamadoService = chamadoService;
    }

    @GetMapping
    public ResponseEntity<List<ChamadoResponseDTO>> buscarTodos() {
        return ResponseEntity.ok(chamadoService.buscarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ChamadoResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(chamadoService.buscarPorId(id));
    }

    @GetMapping("/setor")
    public ResponseEntity<List<ChamadoResponseDTO>> buscarPorSetor(@RequestParam String nome) {
        return ResponseEntity.ok(chamadoService.buscarPorSetor(nome));
    }

    @GetMapping("/prioridade")
    public ResponseEntity<List<ChamadoResponseDTO>> buscarPorPrioridade(@RequestParam String nivel) {
        return ResponseEntity.ok(chamadoService.buscarPorPrioridade(nivel));
    }

    @GetMapping("/busca")
    public ResponseEntity<List<ChamadoResponseDTO>> buscarPorTitulo(@RequestParam String texto) {
        return ResponseEntity.ok(chamadoService.buscarPorTitulo(texto));
    }

    @GetMapping("/criticos")
    public ResponseEntity<List<ChamadoResponseDTO>> buscarCriticos() {
        return ResponseEntity.ok(chamadoService.buscarCriticos());
    }

    @GetMapping("/resumo")
    public ResponseEntity<Map<String, Long>> resumoChamados() {
        return ResponseEntity.ok(chamadoService.resumoChamados());
    }

    @PostMapping
    public ResponseEntity<ChamadoResponseDTO> inserir(@RequestBody ChamadoRequestDTO dto) {
        ChamadoResponseDTO criado = chamadoService.inserir(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ChamadoResponseDTO> atualizar(@PathVariable Long id, @RequestBody ChamadoRequestDTO dto) {
        return ResponseEntity.ok(chamadoService.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        chamadoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
