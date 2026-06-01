package com.senai.controle_financeiro.application.gateways;

import com.senai.controle_financeiro.domain.Categoria;

import java.util.List;
import java.util.Optional;

public interface CategoriaGateway {
    Categoria salvar(Categoria categoria);
    List<Categoria> listarTodas();
    Optional<Categoria> buscarPorId(Long id);
}
