package com.pinjamin.loan_service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;

// Penghubung ke user-service lewat REST
@Component
public class CustomerClient {
    private final RestClient restClient;

    // Menyiapkan alamat user-service dari application.properties
    public CustomerClient(@Value("${user-service.url}") String url) {
        this.restClient = RestClient.create(url);
    }

    // Memastikan nasabah terdaftar di user-service
    public void verifyExists(Long customerId) {
        try {
            restClient.get().uri("/customers/{id}", customerId).retrieve().toBodilessEntity();
        } catch (HttpClientErrorException.NotFound e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found");
        } catch (RestClientException e) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "User service unavailable");
        }
    }
}
