import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium {
    public static void main(String[] args) throws Exception {

        String username = "VV295";
        String password = "YOUR_PASSWORD";
        String expectedTitle = "Ion ERP";

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();
            driver.get("https://ion-education.in");

            driver.findElement(By.id("username")).sendKeys(username);
            driver.findElement(By.id("password")).sendKeys(password);
            driver.findElement(By.xpath("//button[@type='submit']")).click();

            Thread.sleep(10000);

            String actualTitle = driver.getTitle();
            boolean isPass = expectedTitle.equals(actualTitle);

            System.out.println("RESULT: " + (isPass ? "PASS" : "FAIL")
                    + " (Actual Title: " + actualTitle + ")");

            if (!isPass)
                throw new AssertionError("Expected: " + expectedTitle
                        + ", Actual: " + actualTitle);

        } finally {
            driver.quit();
        }
    }
}
