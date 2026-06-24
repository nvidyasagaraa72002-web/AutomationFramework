package com.automation.utils;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {

    private static XSSFWorkbook workbook;
    private static XSSFSheet sheet;

    public ExcelUtils(String excelPath, String sheetName) throws IOException {

        FileInputStream fis = new FileInputStream(excelPath);

        workbook = new XSSFWorkbook(fis);

        sheet = workbook.getSheet(sheetName);
    }

    public int getRowCount() {

        return sheet.getPhysicalNumberOfRows();

    }

    public int getColumnCount() {

        return sheet.getRow(0).getPhysicalNumberOfCells();

    }

    public String getCellData(int row, int column) {

        DataFormatter formatter = new DataFormatter();

        Cell cell = sheet.getRow(row).getCell(column);

        return formatter.formatCellValue(cell);

    }

    public void closeWorkbook() throws IOException {

        workbook.close();

    }
}