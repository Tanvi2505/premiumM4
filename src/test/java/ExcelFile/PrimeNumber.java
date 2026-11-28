package ExcelFile;
import org.testng.annotations.Test;

public class PrimeNumber {
	String path = "C:\\Users\\HP\\Desktop\\Book2.xlsx";
    @Test
    public void printPrimeNumbers() {

        int a[][] = {
            {1, 2},
            {3, 4},
            {5, 6},
            {7, 8},
            {9, 10}
        };

        System.out.println("Prime numbers:");

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {

                int n = a[i][j];
                int count = 0;

                for (int k = 1; k <= n; k++) {
                    if (n % k == 0) {
                        count++;
                    }
                }

                if (count == 2) {
                    System.out.print(n + " ");
                }
            }
        }
    }
}