package Utilities;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;

public class ExcelUtils {
    public static Object[][] readData(String path, String sheetName) throws IOException {
        FileInputStream file = new FileInputStream(path);
        Workbook workbook = new XSSFWorkbook(file);
        Sheet sheet = workbook.getSheet(sheetName);

        int rows = sheet.getLastRowNum();
        int cols = sheet.getRow(0).getLastCellNum();

        Object[][]data = new Object[rows][cols];

        DataFormatter formatter = new DataFormatter();
        for(int i=1;i<=rows;i++){
            for(int j=0;j<cols;j++){
                data[i-1][j]= formatter.formatCellValue(sheet.getRow(i).getCell(j));
            }
        }

        workbook.close();
        file.close();
        return data;
    }
}
