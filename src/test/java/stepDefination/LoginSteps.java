package stepDefination;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import utlity.ExcelReader;

import java.io.IOException;

import static org.testng.reporters.jq.BasePanel.C;

public class LoginSteps {
    WebDriver driver;

    @Given("user launches the Chrome browser")
    public void user_launches_the_chrome_browser() {
        System.setProperty("webdriver.edge.driver", "C:\\Users\\DELL\\Desktop\\msedgedriver.exe");
        driver=new EdgeDriver();
        driver.manage().window().maximize();
    }

    @When("user opens the login page")
    public void user_opens_the_login_page() {
        driver.get("https://www.saucedemo.com/");
    }

    @And("user enters username and password from Excel file")
    public void user_enters_username_and_password_from_excel_file() throws IOException {
        String filePath = "C:\\Users\\DELL\\Desktop\\LoginData.xls";
        String[] data = ExcelReader.readLoginData(filePath);
        String username = data[0];
        String password = data[1];

        driver.findElement(By.id("user-name")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("login-button")).click();
    }

    @Then("user should be logged in successfully")
    public void user_should_be_logged_in_successfully() {
        String currentUrl = driver.getCurrentUrl();
        if (currentUrl.contains("inventory")) {
            System.out.println("✅ Login successful!");
        } else {
            System.out.println("❌ Login failed!");
        }
        driver.quit();
    }
}
