package ExcelFile;

import org.testng.annotations.Test;

public class EvenOdd {
	String path = "C:\\Users\\HP\\Desktop\\Book2.xlsx";
	    @Test
	    public void printOddEven() {

	        int a[][] = {{1, 2},{3, 4},{5, 6},{7, 8},{9, 10}};

	        System.out.println("Odd numbers:");

	        for (int i = 0; i < a.length; i++) {
	            for (int j = 0; j < a[i].length; j++) {
	                if (a[i][j] % 2 != 0) {
	                    System.out.print(a[i][j] + " ");
	                }
	            }
	        }

	        System.out.println("\nEven numbers:");

	        for (int i = 0; i < a.length; i++) {
	            for (int j = 0; j < a[i].length; j++) {
	                if (a[i][j] % 2 == 0) {
	                    System.out.print(a[i][j] + " ");
	                }
	            }
	        }
	    }
	}
