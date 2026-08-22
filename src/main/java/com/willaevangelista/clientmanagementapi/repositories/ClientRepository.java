package com.willaevangelista.clientmanagementapi.repositories;

import com.willaevangelista.clientmanagementapi.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}
