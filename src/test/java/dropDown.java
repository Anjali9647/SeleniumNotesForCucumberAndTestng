import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import java.util.List;

public class dropDown {


    WebDriver driver;

    @Test
    public void dropDown()
    {
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        WebElement dropDown=driver.findElement(By.xpath("//select[@id='dropdown-class-example']"));
        Select dropDown1=new Select(dropDown);
        dropDown1.selectByVisibleText("Option2");
       List<WebElement> options=dropDown1.getOptions();
       for(WebElement option:options)
       {
           String optionText=option.getText();
       }
    }
}
