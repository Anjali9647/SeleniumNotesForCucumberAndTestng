import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class MouseEvenet {

    @Test
    public void MouseEvenet()
    {
        WebDriver driver=new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().window().maximize();
        WebElement frame=driver.findElement(By.xpath("//iframe[@id='courses-iframe']"));
        driver.switchTo().frame(frame);
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement newProduct= driver.findElement(By.xpath("(//a[@href='consulting' and text()='Job Support'])[1]"));
        wait.until(ExpectedConditions.elementToBeClickable(newProduct));
        newProduct.click();
    }
}
