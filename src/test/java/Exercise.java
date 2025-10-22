import org.junit.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class Exercise {

    private static WebDriver driver;

    @BeforeClass
    public static void setUp() {
        driver = new ChromeDriver(); // fix shadowing
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterClass
    public static void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testLogin() throws IOException, InterruptedException {
        String excelPath = "src/test/java/Testdata/loginCredentials.xlsx";
        Object[][] loginData = ExcelReadOperations.getLoginData(excelPath);

        // Limit test to 3 times
        int count = Math.min(loginData.length, 3);

        for (int i = 0; i < count; i++) {
            Object[] credentials = loginData[i];
            try {
                String username = (String) credentials[0];
                String password = (String) credentials[1];

                // Open local HTML login page
                driver.get("D:\\SeleniumTesting\\SeleniumTesting\\src\\test\\java\\login.html"); // change path to your login.html

                WebElement usernameField = driver.findElement(By.id("username"));
                WebElement passwordField = driver.findElement(By.id("password"));
                WebElement loginButton = driver.findElement(By.id("loginBtn"));

                usernameField.clear();
                usernameField.sendKeys(username);
                passwordField.clear();
                passwordField.sendKeys(password);
                loginButton.click();

                Thread.sleep(1000); // wait for message

                // Take screenshot automatically
                File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                FileHandler.copy(srcFile, new File("D:\\SeleniumTesting\\SeleniumTesting\\src\\test\\java\\screenshots\\" + username + "_screenshot.png"));

                // Logout
                WebElement logoutBtn = driver.findElement(By.id("logoutBtn"));
                logoutBtn.click();
                Thread.sleep(500);

            } catch (Exception e) {
                System.out.println("Error during login for one test data: " + e.getMessage());
            }
        }
    }
}
