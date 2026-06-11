package com.sominkor.salesminerals.api.controller;


import com.sominkor.salesminerals.application.service.DriverService;
import com.sominkor.salesminerals.dto.DriverDTO;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/drivers")
public class DriverController {

    private final DriverService driverService;

    public DriverController(DriverService driverService) {
        this.driverService = driverService;
    }

    @PostMapping
    public ResponseEntity<DriverDTO> createDriver(@Valid @RequestBody DriverDTO driver) {
        DriverDTO createdDriver = driverService.createDriver(driver);

        return new ResponseEntity<>(createdDriver, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DriverDTO> getDriverById(@PathVariable Long id) {
        DriverDTO driver = driverService.getDriverById(id);

        return ResponseEntity.ok(driver);
    }

    @GetMapping
    public ResponseEntity<Page<DriverDTO>> getAllDrivers(Pageable pageable) {
        Page<DriverDTO> driveres = driverService.getAllDrivers(pageable);

        return ResponseEntity.ok(driveres);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DriverDTO> updateDriver(@PathVariable Long id, @Valid @RequestBody DriverDTO driverDTO) {
        DriverDTO updatedDriverDTO = driverService.updateDriver(id, driverDTO);

        return ResponseEntity.ok(updatedDriverDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDriver(@PathVariable Long id) {
        driverService.deleteDriver(id);
        return ResponseEntity.noContent().build();
    }

    // Additional search endpoint example
    @GetMapping("/search")
    public ResponseEntity<Page<DriverDTO>> searchDrivers(
            @RequestParam(required = false) String name, Pageable pageable) {
        Page<DriverDTO> driverDTOS = driverService.searchDrivers(name, pageable);

        return ResponseEntity.ok(driverDTOS);
    }
}