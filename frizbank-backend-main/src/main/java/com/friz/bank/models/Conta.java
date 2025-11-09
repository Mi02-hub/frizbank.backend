package com.friz.bank.models;

import jakarta.persistence.Entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "tb_contas")
public class Conta {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String saldo;
    private String ganhos;
    private String extrato;

    public Conta(String saldo, String ganhos, String extrato) {
        this.saldo = saldo;
        this.ganhos = ganhos;
        this.extrato = extrato;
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
    public void setSaldo(String saldo) {
        this.saldo = saldo;
    }
    public void setGanhos(String ganhos) {
        this.ganhos = ganhos;
    }
    public void setExtrato(String extrato) {
        this.extrato = extrato;
    }
    
    public Long getId() {
        return id;
    }
}
