package com.willaevangelista.clientmanagementapi.services;

import com.willaevangelista.clientmanagementapi.dto.ClientDTO;
import com.willaevangelista.clientmanagementapi.entities.Client;
import com.willaevangelista.clientmanagementapi.repositories.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ClientService {

    @Autowired
    private ClientRepository clientRepository;

    @Transactional(readOnly = true)
    public ClientDTO findById(Long id) {
        Client client = clientRepository.findById(id).get();
        return new ClientDTO(client);
    }

}
