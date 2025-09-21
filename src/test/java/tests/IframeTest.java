package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class IframeTest {
    WebDriver driver;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void testIframeTextEdit() throws InterruptedException {
        driver.get("https://the-internet.herokuapp.com/iframe");
         Thread.sleep(3000);
        // Switch to iframe by ID or WebElement
        WebElement iframe = driver.findElement(By.id("mce_0_ifr"));
        driver.switchTo().frame(iframe);
        Thread.sleep(5000);

        // Locate the text area and clear/write text
        WebElement editor = driver.findElement(By.id("tinymce"));
//       
//        editor.clear();
//        Thread.sleep(5000);
//
        editor.sendKeys("Hello from Selenium!");
        Thread.sleep(3000);
//
//        // Optional pause to see result
//
//        // Switch back to main content
//        driver.switchTo().defaultContent();
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
