package stepDefination;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;

import java.io.File;

public class downloadFile {
     WebDriver driver;
     String fileName;
    @Given("click on {string}")
    public void click_on(String string) {
        System.setProperty("webdriver.edge.driver", "C:\\Users\\DELL\\Desktop\\msedgedriver.exe");
        //WebDriverManager.edgedriver().setup();
        driver=new EdgeDriver();
        driver.manage().window().maximize();
        driver.get(string);
        driver.manage().window().maximize();

    }
    @When("click on link {string}")
    public void click_on_link(String string) {
        fileName=string;
        driver.findElement(By.xpath("//a[text()='" + string + "']")).click();

    }
    @Then("check file is present")
    public void check_file_is_present() {
       File file=new File("C:\\Users\\DELL\\Downloads\\"+fileName);
       Assert.assertTrue(file.exists());
    }
}
