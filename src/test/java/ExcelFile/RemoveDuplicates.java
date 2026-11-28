package ExcelFile;


import org.testng.annotations.Test;

public class RemoveDuplicates {
	String path = "C:\\Users\\HP\\Desktop\\Book2.xlsx";
    @Test
    public void removeDuplicates() {

        String s = "1123344";
        String result = "";

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (result.indexOf(ch) == -1) {
                result = result + ch;
            }
        }

        System.out.println("Original: " + s);
        System.out.println("After removing duplicates: " + result);
    }
}