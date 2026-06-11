package com.sominkor.salesminerals.api.controller;

import com.sominkor.salesminerals.application.service.MineralService;
import com.sominkor.salesminerals.dto.MineralDTO;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/minerals")
public class MineralController {

    private final MineralService mineralService;

    public MineralController(MineralService mineralService) {
        this.mineralService = mineralService;
    }

    @PostMapping
    public ResponseEntity<MineralDTO> createMineral(@Valid @RequestBody MineralDTO mineral) {
        MineralDTO createdMineral = mineralService.createMineral(mineral);

        return new ResponseEntity<>(createdMineral, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MineralDTO> getMineralById(@PathVariable Long id) {
        MineralDTO mineral = mineralService.getMineralById(id);

        return ResponseEntity.ok(mineral);
    }

    @GetMapping
    public ResponseEntity<Page<MineralDTO>> getAllMinerals(Pageable pageable) {


        Pageable sortedPageable = PageRequest.of(
                pageable.getPageNumber(),
                pageable.getPageSize(),
                Sort.by("id").ascending()
        );


        Page<MineralDTO> mineral = mineralService.getAllMinerals(sortedPageable);

        return ResponseEntity.ok(mineral);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MineralDTO> updateMineral(@PathVariable Long id, @Valid @RequestBody MineralDTO mineralDTO) {
        MineralDTO MineraldMineralDTO = mineralService.updateMineral(id, mineralDTO);

        return ResponseEntity.ok(MineraldMineralDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMineral(@PathVariable Long id) {

        mineralService.deleteMineral(id);

        return ResponseEntity.noContent().build();
    }

    // Additional search endpoint example
    @GetMapping("/search")
    public ResponseEntity<Page<MineralDTO>> searchMinerals(
            @RequestParam(required = false) String name, Pageable pageable) {

        Page<MineralDTO> mineralDTOS = mineralService.searchMinerals(name, pageable);

        return ResponseEntity.ok(mineralDTOS);
    }
}