package utilities;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {
	
	
	public static String readExcelCell(String filePath, String sheetName, int rowNumber, int columnNumber) {
        String cellValue = "";
        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet != null) {
                Row row = sheet.getRow(rowNumber);
                if (row != null) {
                    Cell cell = row.getCell(columnNumber);
                    if (cell != null) {
                    	switch (cell.getCellType()) {
                        case STRING:
                            cellValue = cell.getStringCellValue();
                            break;
                        case NUMERIC:
                            if (DateUtil.isCellDateFormatted(cell)) {
                                cellValue = cell.getDateCellValue().toString();
                            } else {
                                cellValue = String.valueOf(cell.getNumericCellValue());
                            }
                            break;
                        case BOOLEAN:
                            cellValue = String.valueOf(cell.getBooleanCellValue());
                            break;
                        case FORMULA:
                            cellValue = cell.getCellFormula();
                            break;
                        case BLANK:
                            cellValue = "";
                            break;
                        default:
                            cellValue = "Unsupported cell type";
                    }
                    }
                } else {
                    System.out.println("Row not found");
                }
            } else {
                System.out.println("Sheet not found");
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
        return cellValue;
    }
	
	public static void writeExcelCell(String filePath, String sheetName, int rowNumber, int columnNumber, String valueToWrite) {
        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                // If sheet does not exist, create it
                sheet = workbook.createSheet(sheetName);
            }

            Row row = sheet.getRow(rowNumber);
            if (row == null) {
                // If row does not exist, create it
                row = sheet.createRow(rowNumber);
            }

            Cell cell = row.getCell(columnNumber);
            if (cell == null) {
                // If cell does not exist, create it
                cell = row.createCell(columnNumber);
            }

            cell.setCellValue(valueToWrite);

            // Write changes to the file
            try (FileOutputStream fos = new FileOutputStream(filePath)) {
                workbook.write(fos);
            }

            System.out.println("Value written successfully");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
