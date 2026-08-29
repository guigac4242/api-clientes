package br.com.cotiinformatica.api_clientes.entities;

import lombok.Data;

import java.time.LocalDate;

@Data
public class Cliente {

    private Integer id;
    private String nome;
    private String email;
    private String cpf;
    private LocalDate dataHoraCadastro;
    private LocalDate dataHoraAlteração;
    private LocalDate dataHoraExclusao;
    private boolean ativo;
}
