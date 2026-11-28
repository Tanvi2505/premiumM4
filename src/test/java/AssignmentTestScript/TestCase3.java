//package AssignmentTestScript;
//
//import java.util.List;
//import java.util.Set;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
//import org.openqa.selenium.WebElement;
//import org.testng.annotations.Test;
//
//import Annotations.BaseClassAssignment;
//
//public class TestCase3 extends BaseClassAssignment  {
//
//    @Test
//    public void digitalDownloadTest() {
//
//        driver.get("https://demowebshop.tricentis.com/");
//
//        String url = driver.getCurrentUrl();
//
//        if (url.contains("demowebshop.tricentis.com")) {
//            System.out.println("URL verified successfully");
//        }
//        else {
//            System.out.println("URL verification failed");
//        }
//
//        String homeWindow = driver.getWindowHandle();
//
//        JavascriptExecutor js = (JavascriptExecutor) driver;
//
//        js.executeScript("window.open('https://demowebshop.tricentis.com/digital-downloads','_blank')");
//
//        Set<String> windows = driver.getWindowHandles();
//
//        for (String window : windows) {
//            if (!window.equals(homeWindow)) {
//                driver.switchTo().window(window);
//            }
//        }
//
//        List<WebElement> products = driver.findElements(
//            By.cssSelector("input.product-box-add-to-cart-button")
//        );
//
//        int count = products.size();
//
//        for (int i = 0; i < count; i++) {
//
//            products = driver.findElements(
//                By.cssSelector("input.product-box-add-to-cart-button")
//            );
//
//            products.get(i).click();
//        }
//
//        System.out.println("All products added to cart");
//
//        driver.get("https://demowebshop.tricentis.com/cart");
//
//        List<WebElement> rows = driver.findElements(
//            By.className("cart-item-row")
//        );
//
//        double highestPrice = -1;
//        String highestProduct = "";
//
//        for (WebElement row : rows) {
//
//            String name = row.findElement(
//                By.cssSelector(".product a")
//            ).getText();
//
//            String priceText = row.findElement(
//                By.className("product-unit-price")
//            ).getText();
//
//            double price = Double.parseDouble(
//                priceText.replace("$", "").replace(",", "").trim()
//            );
//
//            if (price > highestPrice) {
//                highestPrice = price;
//                highestProduct = name;
//            }
//        }
//
//        System.out.println("Highest priced product: " + highestProduct);
//
//        for (WebElement row : rows) {
//
//            String name = row.findElement(
//                By.cssSelector(".product a")
//            ).getText();
//
//            if (name.equals(highestProduct)) {
//
//                row.findElement(
//                    By.name("removefromcart")
//                ).click();
//
//                break;
//            }
//        }
//
//        driver.findElement(By.name("updatecart")).click();
//
//        List<WebElement> updatedRows = driver.findElements(By.className("cart-item-row"));
//        boolean productFound = false;
//
//        for (WebElement row : updatedRows) {
//            String name = row.findElement(By.cssSelector(".product a")).getText();
//            if (name.equals(highestProduct)) {
//                productFound = true;
//                break;
//            }
//        }
//
//        if (!productFound) {
//            System.out.println("Highest priced product removed successfully");
//        }
//        else {
//            System.out.println("Product removal failed");
//        }
//
//        driver.close();
//
//        driver.switchTo().window(homeWindow);
//    }
//}
