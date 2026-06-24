package com.automation.tests;

import com.automation.utils.ExcelUtils;

public class ExcelReadTest {

    public static void main(String[] args) {

        try {

            String excelPath = "testdata/TestData.xlsx";

            ExcelUtils excel = new ExcelUtils(excelPath, "Registration");

            int rows = excel.getRowCount();
            int cols = excel.getColumnCount();

            System.out.println("Rows : " + rows);
            System.out.println("Columns : " + cols);

            for (int i = 1; i < rows; i++) {

                for (int j = 0; j < cols; j++) {

                    System.out.print(excel.getCellData(i, j) + "   ");

                }

                System.out.println();

            }

            excel.closeWorkbook();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

}