package com.seguradora.cotacao.controller;

import com.seguradora.cotacao.entity.Cliente;
import com.seguradora.cotacao.service.ClienteService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

   @PostMapping
    public Cliente criarCliente(@Valid @RequestBody Cliente cliente) { // <-- Olha o @Valid aqui!
        return clienteService.salvarCliente(cliente);
    }

    @GetMapping
    public List<Cliente> listarClientes() {
        return clienteService.listarTodos();
    }

    @PutMapping("/{id}")
    public Cliente atualizarCliente(@PathVariable Integer id, @Valid @RequestBody Cliente cliente) { // <-- E aqui também!
        return clienteService.atualizarCliente(id, cliente);
    }

    @DeleteMapping("/{id}")
    public void deletarCliente(@PathVariable Integer id) {
        clienteService.deletarCliente(id);
    }
}