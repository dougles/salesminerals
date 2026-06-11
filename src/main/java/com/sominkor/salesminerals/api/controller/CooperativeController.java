package com.sominkor.salesminerals.api.controller;


import com.sominkor.salesminerals.application.service.CooperativeDiscountService;
import com.sominkor.salesminerals.application.service.CooperativeService;
import com.sominkor.salesminerals.domain.repository.CooperativeDiscountRepository;
import com.sominkor.salesminerals.dto.CooperativeDTO;
import com.sominkor.salesminerals.dto.CooperativeDiscountDTO;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cooperatives")
public class CooperativeController {

    private final CooperativeService cooperativeService;
    private final CooperativeDiscountService cooperativeDiscountService;

    public CooperativeController(CooperativeService cooperativeService,CooperativeDiscountService cooperativeDiscountService ) {
        this.cooperativeService = cooperativeService;
        this.cooperativeDiscountService = cooperativeDiscountService;
    }

    @PostMapping
    public ResponseEntity<CooperativeDTO> createCooperative(@Valid @RequestBody CooperativeDTO cooperative) {
        CooperativeDTO createdCooperative = cooperativeService.createCooperative(cooperative);

        return new ResponseEntity<>(createdCooperative, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CooperativeDTO> getCooperativeById(@PathVariable Long id) {
        CooperativeDTO cooperative = cooperativeService.getCooperativeById(id);

        return ResponseEntity.ok(cooperative);
    }

    @GetMapping
    public ResponseEntity<Page<CooperativeDTO>> getAllCooperatives(Pageable pageable) {
        Page<CooperativeDTO> cooperatives = cooperativeService.getAllCooperatives(pageable);

        return ResponseEntity.ok(cooperatives);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CooperativeDTO> updateCooperative(@PathVariable Long id, @Valid @RequestBody CooperativeDTO cooperativeDTO) {
        CooperativeDTO updatedCooperativeDTO = cooperativeService.updateCooperative(id, cooperativeDTO);

        return ResponseEntity.ok(updatedCooperativeDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCooperative(@PathVariable Long id) {
        cooperativeService.deleteCooperative(id);
        return ResponseEntity.noContent().build();
    }

    // Additional search endpoint example
    @GetMapping("/search")
    public ResponseEntity<Page<CooperativeDTO>> searchCooperatives(
            @RequestParam(required = false) String name, Pageable pageable) {
        Page<CooperativeDTO> cooperativeDTOs = cooperativeService.searchCooperatives(name, pageable);

        return ResponseEntity.ok(cooperativeDTOs);
    }

    @GetMapping("/{id}/discounts")
    public ResponseEntity<List<CooperativeDiscountDTO>> getDiscountsByCooperativeId(@PathVariable Long id) {

        List<CooperativeDiscountDTO> discounts = cooperativeDiscountService.getDiscountsByCooperativeId(id);

        return ResponseEntity.ok(discounts);
    }

    @PostMapping("/{id}/discounts")
    public ResponseEntity<CooperativeDiscountDTO> getCreateCooperativeDiscount(@PathVariable Long id, @Valid @RequestBody CooperativeDiscountDTO cooperativeDiscountDTO) {

        CooperativeDiscountDTO cooperativeDiscount = cooperativeDiscountService.createCooperativeDiscount(cooperativeDiscountDTO);

        return ResponseEntity.ok(cooperativeDiscount);
    }

    @PutMapping("/{cooperativeId}/discounts/{id}")
    public ResponseEntity<CooperativeDiscountDTO> getUpdateCooperativeDiscount(@PathVariable Long cooperativeId , @PathVariable Long id, @Valid @RequestBody CooperativeDiscountDTO cooperativeDiscountDTO) {
        CooperativeDiscountDTO cooperativeDiscount = cooperativeDiscountService.updateCooperativeDiscount(id, cooperativeDiscountDTO);

        return ResponseEntity.ok(cooperativeDiscount);
    }

    @DeleteMapping("/{cooperativeId}/discounts/{id}")
    public ResponseEntity<Void> deleteCooperative(@PathVariable Long cooperativeId, @PathVariable Long id) {
        cooperativeDiscountService.deleteCooperativeDiscount(id);
        return ResponseEntity.noContent().build();
    }
}