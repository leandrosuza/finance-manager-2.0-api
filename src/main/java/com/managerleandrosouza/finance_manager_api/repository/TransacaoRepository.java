package com.managerleandrosouza.finance_manager_api.repository;

import com.managerleandrosouza.finance_manager_api.model.Transacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransacaoRepository extends JpaRepository<Transacao, Long> {

    List<Transacao> findByUsuarioId(Long usuarioId);

    List<Transacao> findByUsuarioIdAndTipo(Long usuarioId, String tipo);
}
