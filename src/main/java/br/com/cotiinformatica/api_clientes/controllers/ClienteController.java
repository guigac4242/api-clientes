package br.com.cotiinformatica.api_clientes.controllers;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/Clientes")
public class ClienteController {

    @PostMapping
    public String post () {
        //Todo Implementar o Cadastro do Cliente
        return "Cliente cadastrado com sucesso!";
    }

    @PutMapping
    public String put() {
        //Todo Implementar a Edição do Cliente
        return "Cliente atualizado com sucesso!";
    }

    @DeleteMapping
    public String delete() {

        //Todo Implementar a Exclusão do Cliente
        return "Cliente deletado com sucesso!";
    }

    @GetMapping
    public String get() {
        //Todo Implementar a Consulta do Cliente
        return "Listagem de clientes obtida com sucesso!";
    }
}
