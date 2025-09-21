package testBase;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Properties;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {
	public static WebDriver driver;
	public Logger logger; // create variable
	public Properties p;

	@BeforeClass(groups = { "Sanity", "Regression", "Master" })
	@Parameters({ "os", "browser" })
	public void setup(String os, String br) throws IOException {
		// loading config.properties file
		File src = new File("./src//test//resources//config.properties");
		try {
			FileInputStream fis = new FileInputStream(src);
			p = new Properties();
			p.load(fis);
		} catch (Exception e) {
			System.out.println("Exception is " + e.getMessage());
		}
		logger = LogManager.getLogger(this.getClass());
		logger.info("Initializing WebDriver setup...");

		// Launching the Browser
		switch (br.toLowerCase()) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "edge":
			driver = new EdgeDriver();
			break;
		default:
			System.out.println("Invalid browser name..");
			return;
		}

		logger.info("Chrome browser launched successfully.");

		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		String baseUrl = p.getProperty("appURL1"); // reading URL from properties file config
		driver.get(baseUrl);
		logger.info("Navigated to: " + baseUrl);

		driver.manage().window().maximize();
		logger.info("Browser window maximized.");
	}

	@AfterClass(groups = { "Sanity", "Regression", "Master" })
	public void tearDown() {
		try {
			if (driver != null) {
				driver.quit();
				logger.info("Browser closed successfully.");
			}
		} catch (Exception e) {
			logger.error("Error during teardown: " + e.getMessage());
		}
	}

	@SuppressWarnings("deprecation")
	public String randomeString() {
		return RandomStringUtils.randomAlphabetic(5);
	}

	@SuppressWarnings("deprecation")
	public String randomeNumber() {
		return RandomStringUtils.randomNumeric(10);
	}

	public String randomeAlphaNumberic() {
		String generatedString = RandomStringUtils.randomAlphabetic(3);
		String generatedNumber = RandomStringUtils.randomNumeric(3);
		return generatedString + "@" + generatedNumber;
	}

	public String captureScreen(String tname) throws IOException {

		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date(0));

		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);

		String targetFilePath = System.getProperty("user.dir") + "\\screenshots\\" + tname + "_" + timeStamp + ".png";
		File targetFile = new File(targetFilePath);

		sourceFile.renameTo(targetFile);

		return targetFilePath;

	}
}
