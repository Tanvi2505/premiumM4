import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class ReadFromExcelFile {

    String path = "C:\\Users\\HP\\Desktop\\Book1.xlsx";

    @Test
    public void singleDataRead() throws Exception {
        try (FileInputStream fis = new FileInputStream(path);
             Workbook wb = WorkbookFactory.create(fis)) {

            Sheet sh = wb.getSheet("Sheet1");
            DataFormatter formatter = new DataFormatter();

            Row row0 = sh.getRow(0);
            if (row0 != null) {
                Cell cell0 = row0.getCell(0);
                Cell cell1 = row0.getCell(1);

                String email1 = (cell0 != null) ? formatter.formatCellValue(cell0) : "";
                String pass1 = (cell1 != null) ? formatter.formatCellValue(cell1) : "";

                System.out.println(email1);
                System.out.println(pass1);
            }
        }
    }

    @Test
    public void multipleExcelData() throws Exception {
        try (FileInputStream fis = new FileInputStream(path);
             Workbook wb = WorkbookFactory.create(fis)) {

            Sheet sh = wb.getSheet("Sheet1");
            DataFormatter formatter = new DataFormatter();

            int rowCount = sh.getPhysicalNumberOfRows();
            Row headerRow = sh.getRow(0);
            int colCount = (headerRow != null) ? headerRow.getLastCellNum() : 0;

            System.out.println("row size : " + rowCount);
            System.out.println("colom size : " + colCount);

            String[][] str = new String[rowCount][colCount];

            // Read rows and columns safely
            for (int i = 0; i < rowCount; i++) {
                Row row = sh.getRow(i);
                for (int j = 0; j < colCount; j++) {
                    if (row != null && row.getCell(j) != null) {
                        // DataFormatter converts numbers, formulas, strings safely without throwing NPE
                        str[i][j] = formatter.formatCellValue(row.getCell(j));
                    } else {
                        // If cell is empty, store an empty string instead of null
                        str[i][j] = "";
                    }
                }
            }

            // Print all Excel data
            for (int i = 0; i < rowCount; i++) {
                for (int j = 0; j < colCount; j++) {
                    System.out.print(str[i][j] + "\t");
                }
                System.out.println();
            }

            System.out.println("++++++++++++++++++++++++++++");

            // Read individual cells safely
            if (rowCount > 1 && colCount > 1) {
                System.out.println(str[0][0]);
                System.out.println(str[0][1]);
                System.out.println(str[1][0]);
                System.out.println(str[1][1]);
            }
        }
    }
}