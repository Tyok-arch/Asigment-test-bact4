package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;

public class ExcelReader {

    public static String getCellData(
            String filePath,
            String sheetName,
            int rowNum,
            int colNum
    ) throws Exception {

        FileInputStream fis =
                new FileInputStream(filePath);

        Workbook workbook =
                new XSSFWorkbook(fis);

        Sheet sheet =
                workbook.getSheet(sheetName);

        Row row =
                sheet.getRow(rowNum);

        Cell cell =
                row.getCell(colNum);

        String value =
                cell.toString();

        workbook.close();
        fis.close();

        return value;
    }
}