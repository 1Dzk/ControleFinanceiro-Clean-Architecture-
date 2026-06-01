package com.senai.controle_financeiro.application.usecases;

import com.senai.controle_financeiro.application.gateways.TransacaoGateway;

public class TransacaoUseCases {
    public final TransacaoGateway gateway;

    public TransacaoUseCases(TransacaoGateway gateway) {
        this.gateway = gateway;
    }
}
