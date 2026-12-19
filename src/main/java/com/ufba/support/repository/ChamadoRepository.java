package com.ufba.support.repository;

import com.ufba.support.model.Chamado;
import com.ufba.support.model.Prioridade;
import com.ufba.support.model.Status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChamadoRepository extends JpaRepository<Chamado, Long> {

    // GET /chamados/setor?nome=financeiro
    List<Chamado> findBySetorIgnoreCase(String setor);

    // GET /chamados/prioridade?nivel=alta
    List<Chamado> findByPrioridade(Prioridade prioridade);

    // GET /chamados/busca?texto=impressora
    List<Chamado> findByTituloContainingIgnoreCase(String titulo);

    // GET /chamados/criticos (ajuste conforme sua regra de negócio)
    List<Chamado> findByPrioridadeAndStatusNot(Prioridade prioridade, Status status);

    // Opcional: contar direto no banco por status para o /chamados/resumo
    long countByStatus(Status status);
}
