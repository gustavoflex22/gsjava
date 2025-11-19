package com.worklife.controller;

import com.worklife.client.ViaCepClient;
import com.worklife.dto.ViaCepDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cep")
public class CepController {

    private final ViaCepClient viaCepClient;

    public CepController(ViaCepClient viaCepClient) {
        this.viaCepClient = viaCepClient;
    }

    @GetMapping("/{cep}")
    public ResponseEntity<ViaCepDTO> findByCep(@PathVariable String cep) {
        ViaCepDTO address = viaCepClient.getAddress(cep);
        return ResponseEntity.ok(address);
    }
}
