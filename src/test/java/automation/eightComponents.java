package automation;

import static org.testng.Assert.assertEquals;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class eightComponents {

    public static void main(String[] args) {

        // 1. Launch Browser
        WebDriver driver = new ChromeDriver();

        // 2. Maximize Browser
        driver.manage().window().maximize();

        // 3. Apply Implicit Wait
        // Implicit wait is used to set a default waiting time for the WebDriver to wait
        // for elements to appear before throwing an exception.
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // 4. Navigate to URL
        driver.get("https://www.selenium.dev/selenium/web/web-form.html");

        // 5. Get Page Title
        String title = driver.getTitle();
        System.out.println("Page Title: " + title);

        // 6. Verify Page Title
        assertEquals(title, "Web form");

        System.out.println("Test Passed Successfully!");

        // 7. Close Browser
        driver.quit();
    }
}
