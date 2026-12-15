package com.managerleandrosouza.finance_manager_api.dto;

import com.managerleandrosouza.finance_manager_api.model.TipoTransacao;
import java.math.BigDecimal;

public class TransacaoRequest {

    private String descricao;
    private BigDecimal valor;
    private TipoTransacao tipo;

    public TransacaoRequest() {
    }

    public TransacaoRequest(String descricao, BigDecimal valor, TipoTransacao tipo) {
        this.descricao = descricao;
        this.valor = valor;
        this.tipo = tipo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public TipoTransacao getTipo() {
        return tipo;
    }

    public void setTipo(TipoTransacao tipo) {
        this.tipo = tipo;
    }
}
