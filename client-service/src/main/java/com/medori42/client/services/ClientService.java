package com.medori42.client.services;

import com.medori42.client.entities.Client;
import com.medori42.client.repositories.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service class for managing clients.
 */
@Service
public class ClientService {

    @Autowired
    private ClientRepository clientRepository;

    /**
     * Retrieves all clients.
     * 
     * @return List of clients
     */
    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    /**
     * Retrieves a client by ID.
     * 
     * @param id Client ID
     * @return Client entity
     * @throws Exception if not found
     */
    public Client findById(Long id) throws Exception {
        return clientRepository.findById(id)
                .orElseThrow(() -> new Exception("Client not found with ID: " + id));
    }

    /**
     * Adds a new client.
     * 
     * @param client Client to add
     * @return Saved client
     */
    public Client addClient(Client client) {
        return clientRepository.save(client);
    }
}