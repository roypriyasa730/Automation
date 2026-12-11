package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstScript {
    public static void main(String[] args) throws InterruptedException {

        // Step 1: Launch Chrome browser
        WebDriver driver = new ChromeDriver();

        // Step 2: Maximize browser
        driver.manage().window().maximize();

        // Step 3: Open Google website
        driver.get("https://www.google.com");

        // Step 4: Get website title
        String title = driver.getTitle();
        System.out.println("Page Title: " + title);
        // Step 5: Get current URL
        String url = driver.getCurrentUrl();
        System.out.println("Current URL: " + url);
        // Step 6: Find Google search box
        WebElement searchBox = driver.findElement(
                By.name("q"));

        // Step 7: Enter search text
        searchBox.sendKeys("Selenium WebDriver");

        // Step 8: Press Enter
        searchBox.submit();

        // Step 9: Wait for page to load
        Thread.sleep(3000);

        // Step 10: Print new page title
        System.out.println("Search Page: " + driver.getTitle());

        // Step 11: Navigate back
        driver.navigate().back();

        Thread.sleep(2000);

        // Step 12: Navigate forward
        driver.navigate().forward();

        // Step 13: Refresh page
        driver.navigate().refresh();

        // Step 14: Close browser
        driver.quit();

    }
}
