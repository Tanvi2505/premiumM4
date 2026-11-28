
package Annotations;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {

    public static String singleDataRead(String sheet, int row, int col)
            throws EncryptedDocumentException, IOException {

        FileInputStream file = new FileInputStream(".\\src\\test\\resources\\Book1.xlsx");

        Workbook wb = WorkbookFactory.create(file);
        Sheet sh = wb.getSheet(sheet);

        return sh.getRow(row).getCell(col).toString();
    }

    public static String[][] multipleDataRead(String sheet, int Physicalcol)
            throws Exception {

        FileInputStream file1 = new FileInputStream(".\\src\\test\\resources\\Book1.xlsx");

        Workbook wb = WorkbookFactory.create(file1);
        Sheet sh = wb.getSheet(sheet);

        int row = sh.getPhysicalNumberOfRows();
        int col = sh.getRow(Physicalcol).getPhysicalNumberOfCells();

        System.out.println(row);
        System.out.println(col);

        String[][] str = new String[row][col];

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {

                str[i][j] = sh.getRow(i).getCell(j).toString();

            }
        }

        return str;
    }
}
