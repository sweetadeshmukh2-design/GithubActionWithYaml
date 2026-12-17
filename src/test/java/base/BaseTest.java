
package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setup() {

        ChromeOptions options = new ChromeOptions();

        // Detect whether tests are running on GitHub Actions
        boolean isCI = Boolean.parseBoolean(
                System.getenv().getOrDefault("CI", "false")
        );

        if (isCI) {
            // Headless Chrome configuration for GitHub Actions
            options.addArguments("--headless=new");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--disable-gpu");
            options.addArguments("--window-size=1920,1080");
        } else {
            // Normal Chrome configuration for local execution
            options.addArguments("--start-maximized");
        }

        driver = new ChromeDriver(options);

        driver.get("https://demoqa.com/text-box");
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}
