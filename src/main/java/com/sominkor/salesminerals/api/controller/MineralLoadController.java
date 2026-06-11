package com.sominkor.salesminerals.api.controller;

import com.sominkor.salesminerals.application.service.MineralLoadService;
import com.sominkor.salesminerals.dto.MineralLoadDTO;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/loads")
public class MineralLoadController {

    private final MineralLoadService mineralLoadService;

    public MineralLoadController(MineralLoadService mineralLoadService) {
        this.mineralLoadService = mineralLoadService;
    }

    @PostMapping
    public ResponseEntity<MineralLoadDTO> createMineralLoad(@Valid @RequestBody MineralLoadDTO mineralLoad) {
        MineralLoadDTO createdMineralLoad = mineralLoadService.createMineralLoad(mineralLoad);

        return new ResponseEntity<>(createdMineralLoad, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MineralLoadDTO> getMineralLoadById(@PathVariable Long id) {
        MineralLoadDTO mineralLoad = mineralLoadService.getMineralLoadById(id);

        return ResponseEntity.ok(mineralLoad);
    }

    @GetMapping
    public ResponseEntity<Page<MineralLoadDTO>> getAllMineralLoads(Pageable pageable) {

        Pageable sortedPageable = PageRequest.of(
                pageable.getPageNumber(),
                pageable.getPageSize(),
                Sort.by("id").descending()
        );

        Page<MineralLoadDTO> mineralLoads = mineralLoadService.getAllMineralLoads(sortedPageable);

        return ResponseEntity.ok(mineralLoads);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MineralLoadDTO> updateMineralLoad(@PathVariable Long id, @Valid @RequestBody MineralLoadDTO mineralLoadDTO) {
        MineralLoadDTO updatedMineralLoadDTO = mineralLoadService.updateMineralLoad(id, mineralLoadDTO);

        return ResponseEntity.ok(updatedMineralLoadDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMineralLoad(@PathVariable Long id) {
        mineralLoadService.deleteMineralLoad(id);
        return ResponseEntity.noContent().build();
    }

    // Additional search endpoint example
    @GetMapping("/search")
    public ResponseEntity<Page<MineralLoadDTO>> searchMineralLoades(
            @RequestParam(required = false) String internalBatchId, Pageable pageable) {
        Page<MineralLoadDTO> mineralLoadDTOS = mineralLoadService.searchMineralLoads(internalBatchId, pageable);

        return ResponseEntity.ok(mineralLoadDTOS);
    }

}
