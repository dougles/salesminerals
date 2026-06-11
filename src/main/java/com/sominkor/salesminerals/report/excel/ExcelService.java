package com.sominkor.salesminerals.report.excel;


import com.sominkor.salesminerals.domain.model.MineralLoad;
import com.sominkor.salesminerals.domain.repository.MineralLoadRepository;
import com.sominkor.salesminerals.dto.report.NumVal;
import com.sominkor.salesminerals.dto.report.ReportValue;
import com.sominkor.salesminerals.dto.report.StrVal;

import org.springframework.stereotype.Service;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


import static com.sominkor.salesminerals.report.excel.Constants.LOAD_REPORT_TITLE;

@Service
public class ExcelService {


    private final MineralLoadRepository loadRepository;

    private final ExcelBuilder excelBuilder;


    public ExcelService(MineralLoadRepository loadRepository, ExcelBuilder excelBuilder) {
        this.loadRepository = loadRepository;
        this.excelBuilder = excelBuilder;
    }

    public ByteArrayInputStream exportLoadsToExcel() throws IOException {

        List<String> headers = new ArrayList<String>();
        headers.add("ID");
        headers.add("Codigo Interno");
        headers.add("Peso");
        headers.add("Peso Bruto");
        headers.add("Peso Neto");

        List<MineralLoad> mineralLoads = loadRepository.findAll();

        List<List<ReportValue>> data = mineralLoads.stream().map(mineralLoad -> {

            List<ReportValue> row = new ArrayList<>();
            row.add(new StrVal(mineralLoad.getId().toString()));
            row.add(new StrVal(mineralLoad.getInternalBatchId()));
            row.add(new NumVal(mineralLoad.getDumpTruckWeight()));
            row.add(new NumVal(mineralLoad.getGrossWeight()));
            row.add(new NumVal(mineralLoad.getNetWeight()));

            return row;

        }).toList();

        return excelBuilder.exportToExcel(headers, data, LOAD_REPORT_TITLE);
    }
}
