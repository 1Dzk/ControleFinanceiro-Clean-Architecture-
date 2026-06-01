package com.senai.controle_financeiro.domain;

import com.senai.controle_financeiro.domain.Persistence.Tipo;

import java.time.LocalDate;

public record Transacao(Integer id,
                        Integer contaId,
                        Double valor,
                        LocalDate data,
                        Categoria categoria) {
}
