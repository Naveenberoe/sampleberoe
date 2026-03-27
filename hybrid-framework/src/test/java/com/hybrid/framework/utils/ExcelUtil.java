package com.hybrid.framework.utils;

import java.io.IOException;
import java.io.InputStream;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public final class ExcelUtil {

    private ExcelUtil() {
    }

    public static Object[][] readSheet(String resourcePath, String sheetName) {
        try (InputStream input = ExcelUtil.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (input == null) {
                throw new IllegalArgumentException("Excel resource not found: " + resourcePath);
            }

            try (Workbook workbook = new XSSFWorkbook(input)) {
                Sheet sheet = workbook.getSheet(sheetName);
                if (sheet == null) {
                    throw new IllegalArgumentException("Sheet not found: " + sheetName);
                }

                int rowCount = sheet.getPhysicalNumberOfRows();
                if (rowCount < 2) {
                    return new Object[0][0];
                }

                int columnCount = sheet.getRow(0).getPhysicalNumberOfCells();
                Object[][] data = new Object[rowCount - 1][columnCount];
                DataFormatter formatter = new DataFormatter();

                for (int i = 1; i < rowCount; i++) {
                    Row row = sheet.getRow(i);
                    for (int j = 0; j < columnCount; j++) {
                        data[i - 1][j] = row == null ? "" : formatter.formatCellValue(row.getCell(j));
                    }
                }

                return data;
            }
        } catch (IOException e) {
            throw new IllegalStateException("Unable to read Excel test data", e);
        }
    }
}
