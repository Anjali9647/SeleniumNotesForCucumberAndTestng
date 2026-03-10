import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.io.IOException;

public class TakScreenshot {



    WebDriver driver;
    @Test
    public void fullScreenshot() throws IOException {
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        FullScreenshot.takeScreenshot(driver,"newScreenshot");
    }
}
