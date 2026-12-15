package com.managerleandrosouza.finance_manager_api.controller;

import com.managerleandrosouza.finance_manager_api.dto.TransacaoRequest;
import com.managerleandrosouza.finance_manager_api.dto.TransacaoResponse;
import com.managerleandrosouza.finance_manager_api.service.FinancaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/financas")
public class FinancaController {

    @Autowired
    private FinancaService financaService;

    @PostMapping("/transacoes")
    public ResponseEntity<TransacaoResponse> criarTransacao(
            Authentication authentication,
            @RequestBody TransacaoRequest request) {
        Long usuarioId = (Long) authentication.getPrincipal();
        TransacaoResponse response = financaService.criarTransacao(usuarioId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/transacoes")
    public ResponseEntity<List<TransacaoResponse>> listarTransacoes(Authentication authentication) {
        Long usuarioId = (Long) authentication.getPrincipal();
        List<TransacaoResponse> transacoes = financaService.listarTransacoes(usuarioId);
        return ResponseEntity.ok(transacoes);
    }

    @GetMapping("/saldo")
    public ResponseEntity<BigDecimal> calcularSaldo(Authentication authentication) {
        Long usuarioId = (Long) authentication.getPrincipal();
        BigDecimal saldo = financaService.calcularSaldo(usuarioId);
        return ResponseEntity.ok(saldo);
    }

    @DeleteMapping("/transacoes/{id}")
    public ResponseEntity<Void> deletarTransacao(@PathVariable Long id) {
        financaService.deletarTransacao(id);
        return ResponseEntity.noContent().build();
    }
}
