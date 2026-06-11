package com.sominkor.salesminerals.api.controller;


import com.sominkor.salesminerals.application.service.DiscountService;
import com.sominkor.salesminerals.dto.DiscountDTO;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/discounts")
public class DiscountController {

    private final DiscountService discountService;

    public DiscountController(DiscountService discountService) {
        this.discountService = discountService;
    }

    @PostMapping
    public ResponseEntity<DiscountDTO> createDiscount(@Valid @RequestBody DiscountDTO discount) {
        DiscountDTO createdDiscount = discountService.createDiscount(discount);

        return new ResponseEntity<>(createdDiscount, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DiscountDTO> getDiscountById(@PathVariable Long id) {
        DiscountDTO discount = discountService.getDiscountById(id);

        return ResponseEntity.ok(discount);
    }

    @GetMapping
    public ResponseEntity<Page<DiscountDTO>> getAllDiscounts(Pageable pageable) {
        Page<DiscountDTO> discounts = discountService.getAllDiscounts(pageable);

        return ResponseEntity.ok(discounts);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DiscountDTO> updateDiscount(@PathVariable Long id, @Valid @RequestBody DiscountDTO discountDTO) {
        DiscountDTO updatedDiscountDTO = discountService.updateDiscount(id, discountDTO);

        return ResponseEntity.ok(updatedDiscountDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDiscount(@PathVariable Long id) {
        discountService.deleteDiscount(id);
        return ResponseEntity.noContent().build();
    }

    // Additional search endpoint example
    @GetMapping("/search")
    public ResponseEntity<Page<DiscountDTO>> searchDiscounts(
            @RequestParam(required = false) String name, Pageable pageable) {
        Page<DiscountDTO> discountDTOS = discountService.searchDiscounts(name, pageable);

        return ResponseEntity.ok(discountDTOS);
    }
}