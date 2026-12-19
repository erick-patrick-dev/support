package com.ufba.support.service;

import com.ufba.support.dto.ChamadoRequestDTO;
import com.ufba.support.dto.ChamadoResponseDTO;
import com.ufba.support.model.Chamado;
import com.ufba.support.model.Prioridade;
import com.ufba.support.model.Status;
import com.ufba.support.repository.ChamadoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class ChamadoService {

    private final ChamadoRepository chamadoRepository;

    public ChamadoService(ChamadoRepository chamadoRepository) {
        this.chamadoRepository = chamadoRepository;
    }

    public List<ChamadoResponseDTO> buscarTodos() {
        return chamadoRepository.findAll()
                .stream()
                .map(ChamadoResponseDTO::fromEntity)
                .toList();
    }

    public ChamadoResponseDTO buscarPorId(Long id) {
        if (id <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID inválido");
        }
        Chamado chamado = chamadoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Chamado não encontrado"));
        return ChamadoResponseDTO.fromEntity(chamado);
    }

    public List<ChamadoResponseDTO> buscarPorSetor(String nome) {
        List<ChamadoResponseDTO> resultado = chamadoRepository.findBySetorIgnoreCase(nome)
                .stream()
                .map(ChamadoResponseDTO::fromEntity)
                .toList();
        if (resultado.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Nenhum chamado encontrado para o setor");
        }
        return resultado;
    }

    public List<ChamadoResponseDTO> buscarPorPrioridade(String nivel) {
        Prioridade prioridade;
        try {
            prioridade = Prioridade.valueOf(nivel.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Prioridade inválida");
        }

        List<ChamadoResponseDTO> resultado = chamadoRepository.findByPrioridade(prioridade)
                .stream()
                .map(ChamadoResponseDTO::fromEntity)
                .toList();
        if (resultado.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Nenhum chamado encontrado para a prioridade");
        }
        return resultado;
    }

    public List<ChamadoResponseDTO> buscarPorTitulo(String texto) {
        List<ChamadoResponseDTO> resultado = chamadoRepository.findByTituloContainingIgnoreCase(texto)
                .stream()
                .map(ChamadoResponseDTO::fromEntity)
                .toList();
        if (resultado.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Nenhum chamado encontrado com esse texto");
        }
        return resultado;
    }

    public List<ChamadoResponseDTO> buscarCriticos() {
        List<ChamadoResponseDTO> resultado = chamadoRepository
                .findByPrioridadeAndStatus(Prioridade.ALTA, Status.ABERTO)
                .stream()
                .map(ChamadoResponseDTO::fromEntity)
                .toList();
        if (resultado.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Nenhum chamado crítico encontrado");
        }
        return resultado;
    }

    public Map<String, Long> resumoChamados() {
        Map<String, Long> resumo = new LinkedHashMap<>();
        resumo.put("Abertos", chamadoRepository.countByStatus(Status.ABERTO));
        resumo.put("Em Andamento", chamadoRepository.countByStatus(Status.EM_ANDAMENTO));
        resumo.put("Resolvidos", chamadoRepository.countByStatus(Status.RESOLVIDO));
        return resumo;
    }

    public ChamadoResponseDTO inserir(ChamadoRequestDTO dto) {
        Chamado chamado = new Chamado();
        chamado.setTitulo(dto.titulo());
        chamado.setSolicitante(dto.solicitante());
        chamado.setSetor(dto.setor());
        chamado.setPrioridade(dto.prioridade());
        chamado.setStatus(dto.status());

        Chamado salvo = chamadoRepository.save(chamado);
        return ChamadoResponseDTO.fromEntity(salvo);
    }

    public ChamadoResponseDTO atualizar(Long id, ChamadoRequestDTO dto) {
        Chamado existente = chamadoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Chamado não encontrado"));

        existente.setTitulo(dto.titulo());
        existente.setSolicitante(dto.solicitante());
        existente.setSetor(dto.setor());
        existente.setPrioridade(dto.prioridade());
        existente.setStatus(dto.status());

        Chamado atualizado = chamadoRepository.save(existente);
        return ChamadoResponseDTO.fromEntity(atualizado);
    }

    public void deletar(Long id) {
        Chamado existente = chamadoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Chamado não encontrado"));
        chamadoRepository.delete(existente);
    }
}
