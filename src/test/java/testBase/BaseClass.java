package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BaseClass {

    public static WebDriver driver; // Static allows Listeners to take screenshots
    public Logger logger;
    public Properties p;
    public static String registeredEmail; // Persists email from TC001 to TC002

    @BeforeClass(groups= {"Sanity","Regression","Master"})
    @Parameters({"os","browser"})
    public void setup(String os, String br) throws IOException {
        FileReader file = new FileReader("./src/test/resources/config.properties");
        p = new Properties();
        p.load(file);
        logger = LogManager.getLogger(this.getClass());

        String env = p.getProperty("execution_env");
        if (env == null) throw new RuntimeException("Missing 'execution_env' in properties!");

        if (env.equalsIgnoreCase("remote")) {
            DesiredCapabilities capabilities = new DesiredCapabilities();
            // OS and Browser logic for Grid
            if(os.equalsIgnoreCase("windows")) capabilities.setPlatform(Platform.WIN11);
            capabilities.setBrowserName(br.equalsIgnoreCase("chrome") ? "chrome" : "MicrosoftEdge");
            driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), capabilities);
        } else {
            // Local execution
            if(br.equalsIgnoreCase("chrome")) driver = new ChromeDriver();
            else if(br.equalsIgnoreCase("edge")) driver = new EdgeDriver();
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(p.getProperty("appURL"));
        driver.manage().window().maximize();
    }

    @AfterClass(groups= {"Sanity","Regression","Master"})
    public void tearDown() {
        if (driver != null) driver.quit();
    }

    public String captureScreen(String tname) {
        String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File source = ts.getScreenshotAs(OutputType.FILE);
            String path = System.getProperty("user.dir") + "\\screenshots\\" + tname + "_" + timeStamp + ".png";
            source.renameTo(new File(path));
            return path;
        } catch (Exception e) { return ""; }
    }

    public String randomeString() { return RandomStringUtils.randomAlphabetic(5); }
    public String randomeNumber() { return RandomStringUtils.randomNumeric(10); }
    public String randomeAlphaNumberic() { return (RandomStringUtils.randomAlphabetic(3) + "@" + RandomStringUtils.randomNumeric(3)); }
}