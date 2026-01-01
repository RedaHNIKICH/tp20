package com.example.clientservice;

import com.example.clientservice.entities.Client;
import com.example.clientservice.repositories.ClientRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;

@EnableDiscoveryClient

@SpringBootApplication
public class ClientApplication {

    public static void main(String[] args) {
        SpringApplication.run(ClientApplication.class, args);
    }

    @Bean
    CommandLineRunner start(ClientRepository clientRepository) {
        return args -> {
            // vider la table si tu veux repartir propre
            clientRepository.deleteAll();

            clientRepository.save(new Client(null, "Mouad Zaouia", 23F));
            clientRepository.save(new Client(null, "Amine SAFI", 23F));
            clientRepository.save(new Client(null, "Amal ALAOUI", 22F));
            clientRepository.save(new Client(null, "Samir RAMI", 22F));

        };
    }

}
