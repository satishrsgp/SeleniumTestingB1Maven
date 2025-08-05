package org.example;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class DynamicExcelWritedemo {
    public static void main(String[] args) throws IOException {
        FileOutputStream file = new FileOutputStream("TestData/DynamicWriteTestData.xlsx");
        XSSFWorkbook workbook =new XSSFWorkbook();
        XSSFSheet sheet =workbook.createSheet("DynamicData");
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter number of rows :");
        int rowCount = scanner.nextInt(); // row count
        System.out.println("Enter cell count :");
        int cellCount = scanner.nextInt(); //column count

        for(int r=0;r<=rowCount;r++){ //for row
            XSSFRow currentRow = sheet.createRow(r);
            for(int c=0;c<cellCount;c++){ //for cell
                XSSFCell cell = currentRow.createCell(c);
                cell.setCellValue(scanner.next());
            }
        }
        workbook.write(file);
        workbook.close();
        file.close();
    }
}
