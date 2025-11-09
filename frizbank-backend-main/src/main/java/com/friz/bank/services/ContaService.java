package com.friz.bank.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.friz.bank.dtos.ContasDTO;
import com.friz.bank.models.Conta;
import com.friz.bank.repository.ContaRepository;

import jakarta.transaction.Transactional;

@Service
public class ContaService {

    @Autowired
    private ContaRepository contaRepository;

    @Transactional
    public ContasDTO criarConta(ContasDTO contasDTO) {
        Conta conta = new Conta(contasDTO.getSaldo(), contasDTO.getGanhos(), contasDTO.getExtrato());
        contaRepository.save(conta);
        return new ContasDTO(conta);
    }

    @Transactional
    public List<ContasDTO> buscarContas() {
        List<Conta> contas = contaRepository.findAll();
        return contas.stream().map(ContasDTO::new).collect(Collectors.toList());
    }

    @Transactional
    public ContasDTO atualizarConta(Long id, ContasDTO contasDTO) {
        Conta conta = contaRepository.findById(id).orElseThrow(() -> new RuntimeException("Conta não encontrada"));
        conta.setSaldo(contasDTO.getSaldo());
        conta.setGanhos(contasDTO.getGanhos());
        conta.setExtrato(contasDTO.getExtrato());
        contaRepository.save(conta);
        return new ContasDTO(conta);
    }

    @Transactional
    public void deletarConta(Long id) {
        contaRepository.deleteById(id);
    }

    @Transactional
    public ContasDTO buscarContaPorId(Long id) {
        Conta conta = contaRepository.findById(id).orElseThrow(() -> new RuntimeException("Conta não encontrada"));
        return new ContasDTO(conta);
    }
}
