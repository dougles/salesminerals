package com.sominkor.salesminerals.api.controller;


import com.sominkor.salesminerals.application.service.MineralLoadService;
import com.sominkor.salesminerals.report.excel.ExcelService;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.ByteArrayInputStream;
import java.io.IOException;

@RestController
@RequestMapping("/api/excel")
public class ExcelController {

    private ExcelService excelService;

    public ExcelController(ExcelService excelService ) {
        this.excelService = excelService;
    }

    @GetMapping("/download/loads")
    public ResponseEntity<InputStreamResource> downloadMineralLoadExcel() throws IOException {


        ByteArrayInputStream in = excelService.exportLoadsToExcel();
        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Disposition", "attachment; filename=loads.xlsx");

        return ResponseEntity
                .ok()
                .headers(headers)
                .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(new InputStreamResource(in));
    }
}