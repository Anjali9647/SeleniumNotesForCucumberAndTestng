import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class dataProvideExample {


   WebDriver driver;

   @BeforeMethod
   public void beforeMethod()
   {
       driver=new ChromeDriver();
       driver.manage().window().maximize();
       driver.get("https://demoqa.com/automation-practice-form");

   }
    @Test(dataProvider ="registerForm")
    public void dataProviderTest(String firstName,String LastName,String email,String number)
    {
        driver.findElement(By.id("firstName")).sendKeys(firstName);
        driver.findElement(By.id("lastName")).sendKeys(LastName);
        driver.findElement(By.xpath("//input[@id='userEmail']")).sendKeys(email);
        driver.findElement(By.xpath("//input[@id=\"userNumber\"]")).sendKeys(number);
        driver.findElement(By.id("submit")).click();

    }
    @DataProvider(name="registerForm")
    public Object[][] registerFormFor()
    {
        return new Object[][]{
                {"Rahul", "Sharma", "rahul@gmail.com", "9876543210"},
                {"Anjali", "Patil", "anjali@gmail.com", "9123456789"},
                {"Amit", "Kumar", "amit@gmail.com", "9988776655"}
        };
    }
}
