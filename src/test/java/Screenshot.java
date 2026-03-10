
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.apache.commons.io.FileUtils;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import java.io.File;
import java.io.IOException;


public class Screenshot {

WebDriver driver;

        @BeforeMethod
        public void BeforeClass()
          {
              driver=new ChromeDriver();
              driver.manage().window().maximize();
           }
    @Test
    public void testScreenshot() throws IOException {
            driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        WebElement Section=driver.findElement(By.id("radio-btn-example"));
        File source=Section.getScreenshotAs(OutputType.FILE);
        File destination=new File("ScreenshotSection.png");
        FileUtils.copyFile(source, destination);
        driver.quit();
    }

    @Test
    public void FullScreenScreeshot()
    {
        //driver.get("")

    }
}
