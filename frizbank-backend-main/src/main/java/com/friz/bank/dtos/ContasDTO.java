package com.friz.bank.dtos;

import com.friz.bank.models.Conta;

public class ContasDTO {

    private Long id;
    private String saldo;
    private String ganhos;
    private String extrato;

    
    public ContasDTO() {
    }

    public ContasDTO(Long id, String saldo, String ganhos, String extrato) {
        this.id = id;
        this.saldo = saldo;
        this.ganhos = ganhos;
        this.extrato = extrato;
    }

    public ContasDTO(Conta conta) {
        this.id = conta.getId();
        this.saldo = conta.getSaldo();
        this.ganhos = conta.getGanhos();
        this.extrato = conta.getExtrato();
    }

    public Long getId() {
        return id;
    }

    public String getSaldo() {
        return saldo;
    }

    public String getGanhos() {
        return ganhos;
    }

    public String getExtrato() {
        return extrato;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setSaldo(String saldo) {
        this.saldo = saldo;
    }

    public void setGanhos(String ganhos) {
        this.ganhos = ganhos;
    }

    public void setExtrato(String extrato) {
        this.extrato = extrato;
    }
}