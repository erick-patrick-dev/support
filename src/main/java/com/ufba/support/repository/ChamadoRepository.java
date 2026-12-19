package com.ufba.support.repository;

import com.ufba.support.model.Chamado;
import com.ufba.support.model.Prioridade;
import com.ufba.support.model.Status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChamadoRepository extends JpaRepository<Chamado, Long> {

    List<Chamado> findBySetorIgnoreCase(String setor);

    List<Chamado> findByPrioridade(Prioridade prioridade);

    List<Chamado> findByTituloContainingIgnoreCase(String titulo);

    List<Chamado> findByPrioridadeAndStatus(Prioridade prioridade, Status status);

    long countByStatus(Status status);
}
