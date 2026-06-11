package com.sominkor.salesminerals.api.controller;

import com.sominkor.salesminerals.application.service.DumpTruckService;
import com.sominkor.salesminerals.dto.DumpTruckDTO;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/trucks")
public class DumpTruckController {

    private final DumpTruckService dumpTruckService;

    public DumpTruckController(DumpTruckService dumpTruckService) {
            this.dumpTruckService = dumpTruckService;
    }

    @PostMapping
    public ResponseEntity<DumpTruckDTO> createDumpTruck(@Valid @RequestBody DumpTruckDTO batch) {
        DumpTruckDTO createdDumpTruck = dumpTruckService.createDumpTruck(batch);

        return new ResponseEntity<>(createdDumpTruck, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DumpTruckDTO> getDumpTruckById(@PathVariable Long id) {
        DumpTruckDTO batch = dumpTruckService.getDumpTruckById(id);

        return ResponseEntity.ok(batch);
    }

    @GetMapping
    public ResponseEntity<Page<DumpTruckDTO>> getAllDumpTruckes(Pageable pageable) {
        Page<DumpTruckDTO> batches = dumpTruckService.getAllDumpTrucks(pageable);

        return ResponseEntity.ok(batches);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DumpTruckDTO> updateDumpTruck(@PathVariable Long id, @Valid @RequestBody DumpTruckDTO batchDTO) {
        DumpTruckDTO updatedDumpTruckDTO = dumpTruckService.updateDumpTruck(id, batchDTO);

        return ResponseEntity.ok(updatedDumpTruckDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDumpTruck(@PathVariable Long id) {
        dumpTruckService.deleteDumpTruck(id);
        return ResponseEntity.noContent().build();
    }

    // Additional search endpoint example
    @GetMapping("/search")
    public ResponseEntity<Page<DumpTruckDTO>> searchDumpTruckes(
            @RequestParam(required = false) String name, Pageable pageable) {
        Page<DumpTruckDTO> batchDTOS = dumpTruckService.searchDumpTrucks(name, pageable);

        return ResponseEntity.ok(batchDTOS);
    }
}
