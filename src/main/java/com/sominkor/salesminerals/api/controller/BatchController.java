package com.sominkor.salesminerals.api.controller;


import com.sominkor.salesminerals.application.service.BatchService;
import com.sominkor.salesminerals.dto.BatchDTO;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/batches")
public class BatchController {

    private final BatchService batchService;

    public BatchController(BatchService batchService) {
        this.batchService = batchService;
    }

    @PostMapping
    public ResponseEntity<BatchDTO> createBatch(@Valid @RequestBody BatchDTO batch) {
        BatchDTO createdBatch = batchService.createBatch(batch);

        return new ResponseEntity<>(createdBatch, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BatchDTO> getBatchById(@PathVariable Long id) {
        BatchDTO batch = batchService.getBatchById(id);

        return ResponseEntity.ok(batch);
    }

    @GetMapping
    public ResponseEntity<Page<BatchDTO>> getAllBatches(Pageable pageable) {
        Page<BatchDTO> batches = batchService.getAllBatches(pageable);

        return ResponseEntity.ok(batches);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BatchDTO> updateBatch(@PathVariable Long id, @Valid @RequestBody BatchDTO batchDTO) {
        BatchDTO updatedBatchDTO = batchService.updateBatch(id, batchDTO);

        return ResponseEntity.ok(updatedBatchDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBatch(@PathVariable Long id) {
        batchService.deleteBatch(id);
        return ResponseEntity.noContent().build();
    }

    // Additional search endpoint example
    @GetMapping("/search")
    public ResponseEntity<Page<BatchDTO>> searchBatches(
            @RequestParam(required = false) String name, Pageable pageable) {
        Page<BatchDTO> batchDTOS = batchService.searchBatches(name, pageable);

        return ResponseEntity.ok(batchDTOS);
    }
}