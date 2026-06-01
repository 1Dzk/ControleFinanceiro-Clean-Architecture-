package com.senai.controle_financeiro.application.usecases;

import com.senai.controle_financeiro.application.gateways.CategoriaGateway;

public class CategoriaUseCases {
    public final CategoriaGateway gateway;

    public CategoriaUseCases(CategoriaGateway gateway) {
        this.gateway = gateway;
    }
}
