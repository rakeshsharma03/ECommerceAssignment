package com.utility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {

    Workbook workbook;
    Sheet sheet;

    public ExcelUtility(String excelPath,String sheetName) {

        try {

            FileInputStream fis=new FileInputStream(excelPath);

            workbook=new XSSFWorkbook(fis);

            sheet=workbook.getSheet(sheetName);

        }

        catch(IOException e) {

            e.printStackTrace();

        }

    }

    public String getCellData(int row,int column) {

        return sheet.getRow(row).getCell(column).toString();

    }

    public int getRowCount() {

        return sheet.getLastRowNum();

    }

    public int getColumnCount() {

        return sheet.getRow(0).getLastCellNum();

    }

}