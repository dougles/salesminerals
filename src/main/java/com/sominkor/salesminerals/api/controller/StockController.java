package com.sominkor.salesminerals.api.controller;

import com.sominkor.salesminerals.application.service.StockService;
import com.sominkor.salesminerals.dto.StockDTO;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/stocks")
public class StockController {
    private final StockService stockService;

    public StockController(StockService stockService) {
        this.stockService = stockService;
    }

    @PostMapping
    public ResponseEntity<StockDTO> createStock(@Valid @RequestBody StockDTO stock) {
        StockDTO createdStock = stockService.createStock(stock);

        return new ResponseEntity<>(createdStock, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StockDTO> getStockById(@PathVariable Long id) {
        StockDTO stock = stockService.getStockById(id);

        return ResponseEntity.ok(stock);
    }

    @GetMapping
    public ResponseEntity<Page<StockDTO>> getAllStocks(Pageable pageable) {
        Page<StockDTO> stocks = stockService.getAllStocks(pageable);

        return ResponseEntity.ok(stocks);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StockDTO> updateStock(@PathVariable Long id, @Valid @RequestBody StockDTO stockDTO) {
        StockDTO updatedStockDTO = stockService.updateStock(id, stockDTO);

        return ResponseEntity.ok(updatedStockDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStock(@PathVariable Long id) {
        stockService.deleteStock(id);
        return ResponseEntity.noContent().build();
    }

    // Additional search endpoint example
    @GetMapping("/search")
    public ResponseEntity<Page<StockDTO>> searchStocks(
            @RequestParam(required = false) String name, Pageable pageable) {
        Page<StockDTO> stockDTOS = stockService.searchStocks(name, pageable);

        return ResponseEntity.ok(stockDTOS);
    }
}
