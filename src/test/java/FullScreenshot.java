import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;

public class FullScreenshot {


    public static void takeScreenshot(WebDriver driver,String Screenshot) throws IOException {

        TakesScreenshot ts=(TakesScreenshot) driver;
        File Screenshot1=ts.getScreenshotAs(OutputType.FILE);
        File destination = new File("./screenshots/" + Screenshot + ".png");
        FileUtils.copyFile(Screenshot1,destination);


    }
}
