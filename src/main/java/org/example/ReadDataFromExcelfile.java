package org.example;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ReadDataFromExcelfile {
    public static void main(String[] args) throws IOException {
        FileInputStream file = new FileInputStream("TestData/TestData.xlsx");
        XSSFWorkbook workbook = new XSSFWorkbook(file); //file is opened
        // open the sheet
        XSSFSheet sheet = workbook.getSheet("Testdata");
        //XSSFRow row = sheet.getRow(0);
        //XSSFCell cell = row.getCell(0);
        //System.out.println(cell);

        int rowcount = sheet.getLastRowNum(); //Returns count of last row in the excel sheet
        System.out.println("Number of rows: "+rowcount);

        int columncount = sheet.getRow(0).getLastCellNum(); // Returns count of last cell for that row

        System.out.println("Number of columns: "+columncount);

        for(int r=0;r<=rowcount;r++){ //rows iteration
            XSSFRow Currentrow = sheet.getRow(r);
            for(int c=0;c<columncount;c++){//columns iteration
                XSSFCell cell = Currentrow.getCell(c);
                System.out.print(cell+"\t");
            }
            System.out.println();
        }

        workbook.close(); // close workbook
        file.close(); // close file



    }
}
