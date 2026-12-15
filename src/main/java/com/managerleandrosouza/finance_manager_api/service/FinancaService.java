package com.managerleandrosouza.finance_manager_api.service;

import com.managerleandrosouza.finance_manager_api.dto.TransacaoRequest;
import com.managerleandrosouza.finance_manager_api.dto.TransacaoResponse;
import com.managerleandrosouza.finance_manager_api.model.Transacao;
import com.managerleandrosouza.finance_manager_api.model.Usuario;
import com.managerleandrosouza.finance_manager_api.repository.TransacaoRepository;
import com.managerleandrosouza.finance_manager_api.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class FinancaService {

    @Autowired
    private TransacaoRepository transacaoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public TransacaoResponse criarTransacao(Long usuarioId, TransacaoRequest request) {
        Usuario usuario = usuarioRepository.findById(usuarioId)
            .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        Transacao transacao = new Transacao(
            request.getDescricao(),
            request.getValor(),
            request.getTipo(),
            usuario
        );

        transacao = transacaoRepository.save(transacao);

        return converterParaResponse(transacao);
    }

    public List<TransacaoResponse> listarTransacoes(Long usuarioId) {
        return transacaoRepository.findByUsuarioId(usuarioId)
            .stream()
            .map(this::converterParaResponse)
            .collect(Collectors.toList());
    }

    public BigDecimal calcularSaldo(Long usuarioId) {
        List<Transacao> transacoes = transacaoRepository.findByUsuarioId(usuarioId);

        return transacoes.stream()
            .map(t -> t.getTipo().name().equals("RECEITA") ? t.getValor() : t.getValor().negate())
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public void deletarTransacao(Long transacaoId) {
        transacaoRepository.deleteById(transacaoId);
    }

    private TransacaoResponse converterParaResponse(Transacao transacao) {
        return new TransacaoResponse(
            transacao.getId(),
            transacao.getDescricao(),
            transacao.getValor(),
            transacao.getTipo(),
            transacao.getDataHora()
        );
    }
}
