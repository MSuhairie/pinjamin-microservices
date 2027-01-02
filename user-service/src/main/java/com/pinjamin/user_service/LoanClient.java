package com.pinjamin.user_service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;

// Penghubung ke loan-service lewat REST
@Component
public class LoanClient {
    private final RestClient restClient;

    // Menyiapkan alamat loan-service dari application.properties
    public LoanClient(@Value("${loan-service.url}") String url) {
        this.restClient = RestClient.create(url);
    }

    // Memeriksa apakah nasabah punya pinjaman
    public boolean hasLoans(Long customerId) {
        try {
            Boolean result = restClient.get()
                    .uri("/loans/customers/{id}/exists", customerId)
                    .retrieve()
                    .body(Boolean.class);
            return Boolean.TRUE.equals(result);
        } catch (RestClientException e) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Loan service unavailable");
        }
    }
}