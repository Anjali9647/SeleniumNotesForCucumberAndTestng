package stepDefination;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

public class login {
        WebDriver driver;
    @Before
    public void start()
    {
        System.out.println("edge is opening");
        System.setProperty("webdriver.edge.driver", "C:\\Users\\DELL\\Desktop\\msedgedriver.exe");
        //WebDriverManager.edgedriver().setup();
        driver=new EdgeDriver();
    }

    @Given("I open the login page")
    public void i_open_the_login_page() {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();

    }
    @When("I enter valid username and password")
    public void i_enter_valid_username_and_password() {
        driver.manage().timeouts().implicitlyWait( Duration.ofSeconds(1000));
        driver.findElement(By.xpath("//input[@name=\"username\"]")).sendKeys("Admin");
        driver.findElement(By.xpath("//input[@name=\"password\"]")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();

    }
    @Then("I should see the homepage")
    public void i_should_see_the_homepage() {
        String str=driver.findElement(By.cssSelector("span[class='oxd-topbar-header-breadcrumb']")).getText();
        Assert.assertEquals(str,"Dashboard");

    }
    String excelPath = "C:\\Users\\DELL\\Desktop\\LoginData.xlsx";
    @Given("user launches the browser")
    public void user_launches_the_browser() {
        System.out.println("Browser is already launched from Hooks.");
    }
    @When("user navigates to https:\\/\\/practicetestautomation.com\\/practice-test-login\\/")
    public void user_navigates_to_https_practicetestautomation_com_practice_test_login() {
        driver.get("https://practicetestautomation.com/practice-test-login/");
    }
    @When("user enters username and password from Excel row {string}")
    public void user_enters_username_and_password_from_excel_row(String rowNumber) throws IOException {
        int rowNum = Integer.parseInt(rowNumber);
        String[] credentials = readDataFromExcel(rowNum);
        driver.findElement(By.id("username")).sendKeys(credentials[0]);
        driver.findElement(By.id("password")).sendKeys(credentials[1]);
        driver.findElement(By.id("submit")).click();
    }

        public String[] readDataFromExcel(int rowNumber) throws IOException {
            FileInputStream fis = new FileInputStream(excelPath);
            Workbook workbook = new XSSFWorkbook(fis);
            Sheet sheet = workbook.getSheet("Sheet1");

            Row row = sheet.getRow(rowNumber);
            String username = row.getCell(0).getStringCellValue();
            String password = row.getCell(1).getStringCellValue();

            workbook.close();
            fis.close();
            return new String[]{username, password};
    }

    @Then("user should see {string} message")
    public void user_should_see_message(String expected) {
        boolean loginSuccess = driver.getPageSource().contains("Logged In Successfully"); // Adjust message if needed
        if (expected.equalsIgnoreCase("success")) {
            Assert.assertTrue(loginSuccess, "Expected login to succeed but it failed!");
        } else {
            Assert.assertFalse(loginSuccess, "Expected login to fail but it succeeded!");
        }
    }
}