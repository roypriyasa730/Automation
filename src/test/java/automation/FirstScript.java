package automation;

import org.openqa.selenium.WebDriver;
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

    }
}
