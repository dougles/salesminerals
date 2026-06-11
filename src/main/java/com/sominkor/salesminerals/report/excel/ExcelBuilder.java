package com.sominkor.salesminerals.report.excel;

import com.sominkor.salesminerals.dto.report.NumVal;
import com.sominkor.salesminerals.dto.report.ReportValue;
import com.sominkor.salesminerals.dto.report.StrVal;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Component;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Component
public class ExcelBuilder {

    public ByteArrayInputStream exportToExcel(List<String> columns, List<List<ReportValue>> data, String reportName) throws IOException {

        try (Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            Sheet sheet = workbook.createSheet(reportName);

            // Create header row
            Row headerRow = sheet.createRow(0);

            for (int i = 0; i < columns.size(); i++) {
                String column = columns.get(i);
                headerRow.createCell(i).setCellValue(column);
            }

            AtomicInteger index = new AtomicInteger(1);
            data.stream().forEach( rows ->  {

                Row excelRow = sheet.createRow(index.getAndIncrement());
                for (int j = 0; j < rows.size(); j++) {
                    Object value = rows.get(j);
                     if  (value instanceof StrVal) {
                         excelRow.createCell(j).setCellValue(((StrVal) value).val());
                     } else if (value instanceof NumVal) {
                         NumVal valueNum = (NumVal) value;
                         excelRow.createCell(j).setCellValue(valueNum.val() != null ? valueNum.val().doubleValue() :  0L );
                     }
                }
            });

            workbook.write(out);
            return new ByteArrayInputStream(out.toByteArray());
        }
    }
}
