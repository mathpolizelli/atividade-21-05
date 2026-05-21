package com.example.demo.controllers;

import com.example.demo.dtos.ClienteResponseDTO;
import com.example.demo.models.ClienteModel;
import com.example.demo.services.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    // Endpoint to CREATE a Client and their Products simultaneously
    @PostMapping
    public ResponseEntity<ClienteModel> createCliente(@RequestBody ClienteModel cliente) {
        ClienteModel savedCliente = clienteService.save(cliente);
        return ResponseEntity.ok(savedCliente);
    }

    // Endpoint to GET a Client in your custom JSON format
    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponseDTO> getCliente(@PathVariable Long id) {
        Optional<ClienteModel> clienteOpt = clienteService.findById(id);

        if (clienteOpt.isPresent()) {
            ClienteModel cliente = clienteOpt.get();

            // Map the Entity to your exact JSON format using the DTO
            ClienteResponseDTO response = new ClienteResponseDTO(
                    cliente.getNome(),
                    cliente.getProdutos()
            );

            return ResponseEntity.ok(response);
        }

        return ResponseEntity.notFound().build();
    }
}