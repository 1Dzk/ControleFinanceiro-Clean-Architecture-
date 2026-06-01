package com.senai.controle_financeiro.application.gateways;

import com.senai.controle_financeiro.domain.Conta;

import java.util.Optional;

public interface ContaGateway {
    Conta salvar(Conta conta);
    Optional<Conta> buscarPorId(Long id);
}
