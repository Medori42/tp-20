package com.medori42.client.controllers;

import com.medori42.client.entities.Client;
import com.medori42.client.services.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/client")
public class ClientController {

    @Autowired
    private ClientService service;

    /**
     * Retrieves all clients.
     */
    @GetMapping
    public List<Client> findAll() {
        return service.findAll();
    }

    /**
     * Retrieves a client by ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable Long id) {
        try {
            Client client = service.findById(id);
            return ResponseEntity.ok(client);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Error: " + e.getMessage());
        }
    }

    /**
     * Saves a new client.
     */
    @PostMapping
    public ResponseEntity<Client> save(@RequestBody Client client) {
        Client savedClient = service.addClient(client);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedClient);
    }
}