package org.example;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class WriteExcelfile {
    public static void main(String[] args) throws IOException {
        FileOutputStream file = new FileOutputStream("TestData/WriteTestData.xlsx");
        XSSFWorkbook workbook =new XSSFWorkbook();
        XSSFSheet sheet =workbook.createSheet("Data"); // Created a sheet name as Data
        XSSFRow row = sheet.createRow(0); // Created a row
        XSSFCell cell = row.createCell(0); // created a cell
        cell.setCellValue("Java");
        XSSFCell cell1 = row.createCell(1); // created a cell
        cell1.setCellValue("1235");
        XSSFCell cell2 = row.createCell(2); // created a cell
        cell2.setCellValue("xyz");
        XSSFCell cell3 = row.createCell(3); // created a cell
        cell3.setCellValue("ABC");
        XSSFRow secrow = sheet.createRow(1); // Created a row
        XSSFCell cell0 = secrow.createCell(0); // created a cell //second row
        cell0.setCellValue("Java");
        XSSFCell scell1 = secrow.createCell(1); // created a cell
        scell1.setCellValue("1235");
        XSSFCell scell2 = secrow.createCell(2); // created a cell
        scell2.setCellValue("xyz");
        XSSFCell scell3 = secrow.createCell(3); // created a cell
        scell3.setCellValue("ABC");
        workbook.write(file); // it is like save
        workbook.close();
        file.close();

    }
}
