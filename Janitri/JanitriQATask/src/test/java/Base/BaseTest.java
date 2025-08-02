package Base;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class BaseTest {
    public WebDriver driver;
    public Properties properties;
    public WebDriverWait wait;

    @BeforeClass
    public void setUp() throws IOException, InterruptedException {
        properties = new Properties();
        FileInputStream file = new FileInputStream(System.getProperty("user.dir") + "\\src\\main\\resources\\config.properties");
        properties.load(file);

        // ChromeOptions
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("profile.default_content_setting_values.notifications", 2);
        options.setExperimentalOption("prefs", prefs);

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        driver.manage().window().maximize();
        driver.get(properties.getProperty("url"));

        // Waiting for notification error and handle it
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[contains(text(), 'please allow Notifications')]")));
            // Handle notification prompt if present
            try {
                wait.until(ExpectedConditions.alertIsPresent());
                driver.switchTo().alert().accept();
            } catch (Exception e) {
                // No alert proceed
            }
            driver.switchTo().newWindow(WindowType.TAB);
            driver.get("chrome://settings/content/notifications");
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[contains(@id, 'notifications')]")));
            driver.findElement(By.xpath("//*[contains(@id, 'notifications')]//cr-toggle[@slot='toggle']")).click();
            driver.close();
            driver.switchTo().window(driver.getWindowHandles().toArray()[0].toString());
            driver.navigate().refresh();
        } catch (TimeoutException e) {
            System.out.println("Notification error not found, proceeding.");
        }

        Thread.sleep(2000);
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}