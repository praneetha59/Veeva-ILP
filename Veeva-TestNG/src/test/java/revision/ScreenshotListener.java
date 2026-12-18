package revision;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class ScreenshotListener implements ITestListener {
    @Override
    public void onTestFailure(ITestResult result){
        try{
            BaseTest test = (BaseTest)result.getInstance();
            WebDriver driver = test.driver;
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            Files.createDirectories(Paths.egt("Screenshots"));

        }
    }
}
