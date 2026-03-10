import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.util.Iterator;
import java.util.Set;

public class newTab {

    WebDriver driver;

    @Test
    public void newTab() {
        driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("(//*[@id='opentab'])[1]")).click();
        Set<String> WindowHanles = driver.getWindowHandles();
        Iterator<String> it = WindowHanles.iterator();
        String parentWindow= it.next();
        String childWindow=it.next();
        driver.switchTo().window(childWindow);
        driver.findElement(By.xpath("//a[text()='Access all our Courses']")).click();


    }

    @Test
    public void newWinodw()
    {
        driver=new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().window().maximize();
        driver.findElement(By.id("openwindow")).click();
        Set<String> windowHanldes=driver.getWindowHandles();
        Iterator<String> Window= windowHanldes.iterator();
        String ParentWindow= Window.next();
        String childWindow=Window.next();
        driver.switchTo().window(childWindow);
        driver.findElement(By.xpath("//a[text()='Access all our Courses']")).click();
    }
}
