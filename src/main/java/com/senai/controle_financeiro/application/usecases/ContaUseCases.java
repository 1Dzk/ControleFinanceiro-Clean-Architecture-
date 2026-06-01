package com.senai.controle_financeiro.application.usecases;

import com.senai.controle_financeiro.application.gateways.ContaGateway;

public class ContaUseCases {
    public final ContaGateway gateway;

    public ContaUseCases(ContaGateway gateway) {
        this.gateway = gateway;
    }
}
