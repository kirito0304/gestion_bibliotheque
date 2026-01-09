package com.example.client.Reporsitory;

import com.example.client.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientRpository extends JpaRepository<Client, Integer> {





}

