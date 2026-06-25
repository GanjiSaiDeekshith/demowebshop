package utils;



import org.apache.poi.ss.usermodel.Cell;

import org.apache.poi.ss.usermodel.Row;

import org.apache.poi.xssf.usermodel.XSSFSheet;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;
 
import java.io.File;

import java.io.FileOutputStream;

import java.io.IOException;
 
public class ExcelWriter {
 
    public static void main(String[] args) {

        // 1. Create a blank workbook

        XSSFWorkbook workbook = new XSSFWorkbook();
 
        // 2. Create a blank sheet

        XSSFSheet sheet = workbook.createSheet("LoginData");
 
        // 3. Define the data we want to write (Headers + Login Credentials)

        Object[][] loginDetails = {

                {"Email", "Password", "Expected_Status"},

                {"validuser@example.com", "valid123", "success"},

                {"invaliduser@wipro.com", "wrong123", "failure"},

                {"testuser1@tricentis.com", "pass456", "success"}

        };
 
        // 4. Iterate over the data and write it to the sheet

        int rowNum = 0;

        for (Object[] account : loginDetails) {

            Row row = sheet.createRow(rowNum++);

            int colNum = 0;

            for (Object field : account) {

                Cell cell = row.createCell(colNum++);

                if (field instanceof String) {

                    cell.setCellValue((String) field);

                } else if (field instanceof Integer) {

                    cell.setCellValue((Integer) field);

                }

            }

        }
 
        // 5. Write the workbook to the file system

        try {

            // This will create the file in your src/test/resources folder

            File directory = new File("src/test/resources");

            if (!directory.exists()) {

                directory.mkdirs();

            }

            FileOutputStream out = new FileOutputStream(new File("src/test/resources/TestData.xlsx"));

            workbook.write(out);

            out.close();

            workbook.close();

            System.out.println("TestData.xlsx written successfully on disk.");

        } catch (IOException e) {

            e.printStackTrace();

        }

    }

}
 