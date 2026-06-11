package com.sominkor.salesminerals.api.controller;


import com.sominkor.salesminerals.application.service.SectionService;
import com.sominkor.salesminerals.dto.SectionDTO;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sections")
public class SectionController {

    private final SectionService sectionService;

    public SectionController(SectionService sectionService) {
        this.sectionService = sectionService;
    }

    @PostMapping
    public ResponseEntity<SectionDTO> createStock(@Valid @RequestBody SectionDTO stock) {
        SectionDTO createdStock = sectionService.createStock(stock);

        return new ResponseEntity<>(createdStock, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SectionDTO> getStockById(@PathVariable Long id) {
        SectionDTO stock = sectionService.getStockById(id);

        return ResponseEntity.ok(stock);
    }

    @GetMapping
    public ResponseEntity<Page<SectionDTO>> getAllStocks(Pageable pageable) {
        Page<SectionDTO> stockes = sectionService.getAllStocks(pageable);

        return ResponseEntity.ok(stockes);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SectionDTO> updateStock(@PathVariable Long id, @Valid @RequestBody SectionDTO stockDTO) {
        SectionDTO updatedStockDTO = sectionService.updateStock(id, stockDTO);

        return ResponseEntity.ok(updatedStockDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStock(@PathVariable Long id) {
        sectionService.deleteStock(id);
        return ResponseEntity.noContent().build();
    }

    // Additional search endpoint example
    @GetMapping("/search")
    public ResponseEntity<Page<SectionDTO>> searchStocks(
            @RequestParam(required = false) String name, Pageable pageable) {
        Page<SectionDTO> stockDTOS = sectionService.searchStocks(name, pageable);

        return ResponseEntity.ok(stockDTOS);
    }
}