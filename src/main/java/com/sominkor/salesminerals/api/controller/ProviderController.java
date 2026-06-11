package com.sominkor.salesminerals.api.controller;

import com.sominkor.salesminerals.application.service.ProviderService;
import com.sominkor.salesminerals.dto.ProviderDTO;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/providers")
public class ProviderController {

    private final ProviderService providerService;

    public ProviderController(ProviderService providerService) {
        this.providerService = providerService;
    }

    @PostMapping
    public ResponseEntity<ProviderDTO> createProvider(@Valid @RequestBody ProviderDTO provider) {
        ProviderDTO createdProvider = providerService.createProvider(provider);

        return new ResponseEntity<>(createdProvider, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProviderDTO> getProviderById(@PathVariable Long id) {
        ProviderDTO provider = providerService.getProviderById(id);

        return ResponseEntity.ok(provider);
    }

    @GetMapping
    public ResponseEntity<Page<ProviderDTO>> getAllProviders(Pageable pageable) {
        Page<ProviderDTO> provideres = providerService.getAllProviders(pageable);

        return ResponseEntity.ok(provideres);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProviderDTO> updateProvider(@PathVariable Long id, @Valid @RequestBody ProviderDTO providerDTO) {
        ProviderDTO updatedProviderDTO = providerService.updateProvider(id, providerDTO);

        return ResponseEntity.ok(updatedProviderDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProvider(@PathVariable Long id) {
        providerService.deleteProvider(id);
        return ResponseEntity.noContent().build();
    }

    // Additional search endpoint example
    @GetMapping("/search")
    public ResponseEntity<Page<ProviderDTO>> searchProviders(
            @RequestParam(required = false) String name, Pageable pageable) {
        Page<ProviderDTO> providerDTOS = providerService.searchProviders(name, pageable);

        return ResponseEntity.ok(providerDTOS);
    }
}