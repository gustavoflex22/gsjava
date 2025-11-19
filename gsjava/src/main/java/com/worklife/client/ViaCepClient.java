package com.worklife.client;

import com.worklife.dto.ViaCepDTO;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ViaCepClient {
    
    private final RestTemplate restTemplate;
    private static final String VIACEP_URL = "https://viacep.com.br/ws/{cep}/json/";

    public ViaCepClient() {
        this.restTemplate = new RestTemplate();
    }

    public ViaCepDTO getAddress(String cep) {
        try {
            String cleanCep = cep.replaceAll("[^0-9]", "");
            return restTemplate.getForObject(VIACEP_URL, ViaCepDTO.class, cleanCep);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao buscar CEP: " + e.getMessage());
        }
    }
}
