package com.senai.controle_financeiro.application.gateways;

import com.senai.controle_financeiro.domain.Transacao;

import java.util.List;

public interface TransacaoGateway {
    Transacao salvar(Transacao transacao);
    List<Transacao> listarTodas();
    List<Transacao> buscarPorMesEAno(int mes, int ano);
}
