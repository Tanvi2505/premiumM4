
package ExcelFile;

import org.testng.annotations.Test;
import Annotations.ExcelUtility;

public class ReadFromExcelFile extends ExcelUtility {

    @Test
    public void singleDataRead() throws Exception {

        String email1 = ExcelUtility.singleDataRead("Sheet1", 0, 0);
        String pass1 = ExcelUtility.singleDataRead("Sheet1", 0, 1);

        System.out.println(email1);
        System.out.println(pass1);
    }

    @Test
    public void multipleExcelData() throws Exception {

        String[][] str = ExcelUtility.multipleDataRead("Sheet1", 0);

        for (int i = 0; i < str.length; i++) {

            for (int j = 0; j < str[i].length; j++) {

                System.out.print(str[i][j] + "\t");
            }

            System.out.println();
        }

        System.out.println("++++++++++++++++++++++++++++");

        if (str.length > 1 && str[0].length > 1) {

            System.out.println(str[0][0]);
            System.out.println(str[0][1]);
            System.out.println(str[1][0]);
            System.out.println(str[1][1]);
        }
    }
}
