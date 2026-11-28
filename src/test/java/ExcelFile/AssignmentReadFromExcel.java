package ExcelFile;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class AssignmentReadFromExcel {

    String path = "https://excel.cloud.microsoft/open/onedrive/?docId=F1CB8B8AEA2F4ED8%21s894dd73cd5e64cea95968ae1874fdf05&driveId=F1CB8B8AEA2F4ED8";

    @Test
    public void singleDataRead()
            throws EncryptedDocumentException, IOException {

        try (FileInputStream fis = new FileInputStream(path);
             Workbook wb = WorkbookFactory.create(fis)) {

            Sheet sh = wb.getSheet("Sheet1");

            String email1 = sh.getRow(0).getCell(0).toString();
            String pass1 = sh.getRow(0).getCell(1).toString();

            System.out.println(email1);
            System.out.println(pass1);
        }
    }

    @Test
    public void multipleExcelData()
            throws EncryptedDocumentException, IOException {

        try (FileInputStream fis = new FileInputStream(path);
             Workbook wb = WorkbookFactory.create(fis)) {

            Sheet sh = wb.getSheet("Sheet1");
            int row = sh.getPhysicalNumberOfRows();
            int colom = sh.getRow(0).getPhysicalNumberOfCells();
            System.out.println("row size : " + row);
            System.out.println("colom size" + colom);
            

            String[][] str = new String[row][colom];

            // Read multiple rows and columns
            for (int i = 0; i < 2; i++) {
                for (int j = 0; j < 2; j++) {
                    str[i][j] =
                        sh.getRow(i).getCell(j).toString();
                }
            }

            // excel data
            for (int i = 0; i < 2; i++) {
                for (int j = 0; j < 2; j++) {
                    System.out.println(str[i][j]);
                }
            }

//            System.out.println("++++++++++++++++++++++++++++");
//
//            // Read individual cells
//            System.out.println(str[0][0]);
//            System.out.println(str[0][1]);
//            System.out.println(str[1][0]);
//            System.out.println(str[1][1]);
        }
    }
    
    @Test(enabled=false)
    public void Assignment1() throws EncryptedDocumentException, IOException  {
    	FileInputStream fis = new FileInputStream("C:\\Users\\HP\\Desktop\\Book2.xlsx");
    	Workbook wb = WorkbookFactory.create(fis);
    	Sheet sh = wb.getSheet("Sheet1");
    	int row = sh.getPhysicalNumberOfRows();
    	int column = sh.getRow(0).getPhysicalNumberOfCells();
    	System.out.println("row size:"+row);
    	System.out.println("column size:"+column);
    	double str [][]=new double[row][column];
    	for(int i=0;i<row;i++) {
    		for(int j=0;j<column;j++) {
    			str [i][j]=sh.getRow(i).getCell(j).getNumericCellValue();
    		}
    	}
    	System.out.println("Even Numbers:");
    	for(int i=0;i<row;i++) {
    		for(int j=0;j<column	;j++) {
    			if((str[i][j])%2==0) {
    			System.out.println(str[i][j]);
    			}	
    			}
    	}
    	System.out.println("Odd Numbers:");
    	for(int i=0;i<row;i++) {
    		for(int j=0;j<column	;j++) {
    			if((str[i][j])%2!=0) {
    			System.out.println(str[i][j]);
    			}	
    		}
    	}
    }

    @Test(enabled=false)
    public void primeNumOnly() throws EncryptedDocumentException, IOException  {
    	FileInputStream fis = new FileInputStream("C:\\Users\\HP\\Desktop\\Book2.xlsx");
    	Workbook wb = WorkbookFactory.create(fis);
    	Sheet sh = wb.getSheet("sheet1");
    	int  row =sh.getPhysicalNumberOfRows();
    	int column=sh.getRow(0).getPhysicalNumberOfCells();
    	System.out.println(row);
    	System.out.println(column);
    	int str [][]=new int[row][column];
    	for(int i=0;i<row;i++) {
    		for(int j=0;j<column;j++) {
    			str [i][j]=(int) sh.getRow(i).getCell(j).getNumericCellValue();
    		}
    	}
    		System.out.println("Prime Nubres are");
    		for(int i=0;i<row;i++) {
    			for(int j=0;j<column;j++) {
    				if(isPrime(str[i][j])) {
    					System.out.println(str[i][j]);
    				}
    			}
    		}
    	
    	
    	
    	
    }

    public boolean isPrime(int d) {
    	
    	if(d<=1)
    	return false;
    	
    	if(d==2) {
    		return true;
    	}
    	
    int div =2;
    	while(div<d) {
    		if(d%div==0) {
    			return false;
    		}
    		div++;
    	}
    	return true;
    	
    }

    @Test
    public void removeDuplicate() throws EncryptedDocumentException, IOException  {
    	FileInputStream fis = new FileInputStream("C:\\Users\\HP\\Desktop\\Book3.xlsx");
    	Workbook wb = WorkbookFactory.create(fis);
    	Sheet sh = wb.getSheet("sheet2");
    	int  row =sh.getPhysicalNumberOfRows();
    	int column=sh.getRow(0).getPhysicalNumberOfCells();
    	System.out.println(row);
    	System.out.println(column);
    	int  str [][]=new int[row][column];
    	for(int i=0;i<row;i++) {
    		for(int j=0;j<column;j++) {
    			str [i][j]=(int) sh.getRow(i).getCell(j).getNumericCellValue();
    		}
         }
    	
    	for(int i=0;i<row;i++) {
    		for(int j=0;j<column;j++) {
    			
    	    System.out.println(removedup(str[i][j]));


    }
    	}
    	
    }

    public int removedup(int num) {
    	
    	 int result = 0;
         int place = 1;

         while (num > 0) {
             int digit = num % 10;
             int temp = num / 10;
             boolean duplicate = false;

             while (temp > 0) {
                 if (temp % 10 == digit) {
                     duplicate = true;
                     break;
                 }
                 temp = temp / 10;
             }

             if (!duplicate) {
                 result = digit * place + result;
                 place = place * 10;
             }

             num = num / 10;
         }

    	return result;
    }
    @Test
    
    public void sumOfAllDigit() throws EncryptedDocumentException, IOException  {
    	FileInputStream fis = new FileInputStream("C:\\Users\\HP\\Desktop\\Book3.xlsx");
    	Workbook wb = WorkbookFactory.create(fis);
    	Sheet sh = wb.getSheet("sheet2");
    	int  row =sh.getPhysicalNumberOfRows();
    	int column=sh.getRow(0).getPhysicalNumberOfCells();
    	System.out.println(row);
    	System.out.println(column);
    	int  str [][]=new int[row][column];
    	for(int i=0;i<row;i++) {
    		for(int j=0;j<column;j++) {
    			str [i][j]=(int) sh.getRow(i).getCell(j).getNumericCellValue();
    		}
         }
    	
    	for(int i=0;i<row;i++) {
    		for(int j=0;j<column;j++) {
    			
    	    System.out.println(sumOfAllDigit(str[i][j]));


    		}
    	}
    	
    }

	private int sumOfAllDigit(int num) {
		int sum = 0;
		int res = 0;
		
		int lastdigit = num %10;
		int res1 = lastdigit+sum;
		
		int num1=num /10;

		
		return res;
	}
	
	@Test
	public void removeConsecutive() throws Exception {

	    FileInputStream fis = new FileInputStream("C:\\Users\\HP\\Desktop\\Book3.xlsx");
	    Workbook wb = WorkbookFactory.create(fis);
	    Sheet sh = wb.getSheet("Sheet3");

	    int row = sh.getPhysicalNumberOfRows();

	    for (int i = 0; i < row; i++) {
	        Row r = sh.getRow(i);

	        if (r == null)
	            continue;

	        for (int j = 0; j < r.getLastCellNum(); j++) {

	            Cell cell = r.getCell(j);

	            if (cell != null && cell.getCellType() == CellType.NUMERIC) {

	                String num = String.valueOf(
	                    (long) cell.getNumericCellValue()
	                );

	                String result = "";

	                for (int x = 0; x < num.length(); x++) {

	                    int current = num.charAt(x) - '0';

	                    boolean consecutive = false;

	                    if (x > 0 &&
	                        Math.abs(current - (num.charAt(x - 1) - '0')) == 1) {
	                        consecutive = true;
	                    }

	                    if (x < num.length() - 1 &&
	                        Math.abs(current - (num.charAt(x + 1) - '0')) == 1) {
	                        consecutive = true;
	                    }

	                    if (!consecutive) {
	                        result = result + num.charAt(x);
	                    }
	                }

	                System.out.println(result);
	            }
	        }
	    }

	    wb.close();
	    fis.close();
	}

	@Test
	public void checkPalindrome()
	        throws EncryptedDocumentException, IOException {

	    System.out.println("***Checkpalindrome***");

	    FileInputStream fis = new FileInputStream(path);
	    Workbook wb = WorkbookFactory.create(fis);
	    Sheet sh = wb.getSheet("Sheet4");

	    for (int i = 0; i < sh.getPhysicalNumberOfRows(); i++) {

	        Row r = sh.getRow(i);

	        if (r == null)
	            continue;

	        for (int j = 0; j < r.getLastCellNum(); j++) {

	            Cell cell = r.getCell(j);

	            if (cell != null && cell.getCellType() == CellType.STRING) {

	                String str = cell.getStringCellValue().trim();
	                String rev = "";

	                for (int k = str.length() - 1; k >= 0; k--) {
	                    rev = rev + str.charAt(k);
	                }

	                System.out.println("Original: " + str);
	                System.out.println("Reverse: " + rev);

	                if (str.equalsIgnoreCase(rev)) {
	                    System.out.println(str + " is Palindrome");
	                } else {
	                    System.out.println(str + " is Not Palindrome");
	                }

	                System.out.println("--------------------------");
	            }
	        }
	    }

	    wb.close();
	    fis.close();
	}


	@Test
	public void reverseString()
	        throws EncryptedDocumentException, IOException {

	    System.out.println("***reverseString***");

	    FileInputStream fis = new FileInputStream(path);
	    Workbook wb = WorkbookFactory.create(fis);
	    Sheet sh = wb.getSheet("Sheet4");

	    for (int i = 0; i < sh.getPhysicalNumberOfRows(); i++) {

	        Row r = sh.getRow(i);

	        if (r == null)
	            continue;

	        for (int j = 0; j < r.getLastCellNum(); j++) {

	            Cell cell = r.getCell(j);

	            if (cell != null && cell.getCellType() == CellType.STRING) {

	                String str = cell.getStringCellValue().trim();
	                String rev = "";

	                for (int k = str.length() - 1; k >= 0; k--) {
	                    rev = rev + str.charAt(k);
	                }

	                System.out.println("Original String: " + str);
	                System.out.println("Reversed String: " + rev);
	                System.out.println("--------------------------");
	            }
	        }
	    }

	    wb.close();
	    fis.close();
	}


	@Test
	public void removeDuplicateCharacter()
	        throws EncryptedDocumentException, IOException {


	    FileInputStream fis = new FileInputStream(path);
	    Workbook wb = WorkbookFactory.create(fis);
	    Sheet sh = wb.getSheet("Sheet4");

	    for (int i = 0; i < sh.getPhysicalNumberOfRows(); i++) {

	        Row r = sh.getRow(i);

	        if (r == null)
	            continue;

	        for (int j = 0; j < r.getLastCellNum(); j++) {

	            Cell cell = r.getCell(j);

	            if (cell != null && cell.getCellType() == CellType.STRING) {

	                String str = cell.getStringCellValue().trim();
	                String result = "";

	                for (int k = 0; k < str.length(); k++) {

	                    boolean duplicate = false;

	                    for (int x = 0; x < result.length(); x++) {

	                        if (str.charAt(k) == result.charAt(x)) {
	                            duplicate = true;
	                            break;
	                        }
	                    }

	                    if (!duplicate) {
	                        result = result + str.charAt(k);
	                    }
	                }

	                System.out.println("Original String: " + str);
	                System.out.println("After Removing Duplicates: " + result);
	                System.out.println("--------------------------");
	            }
	        }
	    }

	    wb.close();
	    fis.close();
	}
}