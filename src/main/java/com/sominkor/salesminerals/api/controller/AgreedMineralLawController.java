package com.sominkor.salesminerals.api.controller;

import com.sominkor.salesminerals.application.service.AgreedMineralLawService;
import com.sominkor.salesminerals.dto.AgreedMineralLawDTO;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/agreements")
public class AgreedMineralLawController {

    private final AgreedMineralLawService agreedMineralLawService;

    public AgreedMineralLawController(AgreedMineralLawService agreedMineralLawService) {
        this.agreedMineralLawService = agreedMineralLawService;
    }

    @PostMapping
    public ResponseEntity<AgreedMineralLawDTO> createAgreedMineralLaw(@Valid @RequestBody AgreedMineralLawDTO agreedMineralLaw) {
        AgreedMineralLawDTO createdAgreedMineralLaw = agreedMineralLawService.createAgreedMineralLaw(agreedMineralLaw);

        return new ResponseEntity<>(createdAgreedMineralLaw, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AgreedMineralLawDTO> getAgreedMineralLawById(@PathVariable Long id) {
        AgreedMineralLawDTO agreedMineralLaw = agreedMineralLawService.getAgreedMineralLawById(id);

        return ResponseEntity.ok(agreedMineralLaw);
    }

    @GetMapping
    public ResponseEntity<Page<AgreedMineralLawDTO>> getAllAgreedMineralLawes(Pageable pageable) {
        Page<AgreedMineralLawDTO> agreedMineralLawes = agreedMineralLawService.getAllAgreedMineralLawes(pageable);

        return ResponseEntity.ok(agreedMineralLawes);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AgreedMineralLawDTO> updateAgreedMineralLaw(@PathVariable Long id, @Valid @RequestBody AgreedMineralLawDTO agreedMineralLawDTO) {
        AgreedMineralLawDTO updatedAgreedMineralLawDTO = agreedMineralLawService.updateAgreedMineralLaw(id, agreedMineralLawDTO);

        return ResponseEntity.ok(updatedAgreedMineralLawDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAgreedMineralLaw(@PathVariable Long id) {
        agreedMineralLawService.deleteAgreedMineralLaw(id);
        return ResponseEntity.noContent().build();
    }

    // Additional search endpoint example
    @GetMapping("/search")
    public ResponseEntity<Page<AgreedMineralLawDTO>> searchAgreedMineralLawes(
            @RequestParam(required = false) String internalCode, Pageable pageable) {
        Page<AgreedMineralLawDTO> agreedMineralLawDTOS = agreedMineralLawService.searchAgreedMineralLawes(internalCode, pageable);

        return ResponseEntity.ok(agreedMineralLawDTOS);
    }

}
