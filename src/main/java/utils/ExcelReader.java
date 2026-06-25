package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;
 
public class ExcelReader {
    public static String getCellData(String filePath, String sheetName, int rowNum, int colNum) {
        try {
            FileInputStream file = new FileInputStream(filePath);
            Workbook workbook = new XSSFWorkbook(file);
            Sheet sheet = workbook.getSheet(sheetName);
            String data = sheet.getRow(rowNum).getCell(colNum).toString();
            workbook.close();
            return data;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}