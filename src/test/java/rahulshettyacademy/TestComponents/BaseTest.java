package rahulshettyacademy.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshettyacademy.PageObjects.LandingPage;
import rahulshettyacademy.resourses.ExtentReporterNG;

public class BaseTest{

	public WebDriver driver;
	public LandingPage landingpage;
	public WebDriver InitializeDriver() throws IOException {
		
		
		//properties file
		
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\rahulshettyacademy\\resourses\\GlobalData.properties");
		prop.load(fis);
		String browserName = prop.getProperty("browser");
		if(browserName.equalsIgnoreCase("chrome")) {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		}
		else if(browserName.equalsIgnoreCase("edge")) {
			
			WebDriverManager.chromedriver().setup();
			driver = new EdgeDriver();
		}
		
		else {
			WebDriverManager.chromedriver().setup();
			driver = new FirefoxDriver();
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		return driver;
	}
	
	public List<HashMap<String, String>> getJasonDataToMap(String FilePath) throws IOException {
		String jscontent = FileUtils.readFileToString(new File(FilePath),
				StandardCharsets.UTF_8);

		
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String, String>> data = mapper.readValue(jscontent,new TypeReference<List<HashMap<String,String>>>(){});
		return data;
		}
	
	public String getScreenshot(String testcasename, WebDriver driver) throws IOException {
		TakesScreenshot ts = (TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File file = new File(System.getProperty("user.dir")+"//reports//"+testcasename+".png");
		FileUtils.copyFile(src, file);
		return System.getProperty("user.dir")+"//reports//"+testcasename+".png";
	}
	
	@BeforeMethod(alwaysRun=true) 
	public LandingPage LanuchBrowser() throws IOException {
		driver = InitializeDriver();
		landingpage = new LandingPage(driver);
		landingpage.goTo(); 
		return landingpage;  
	}
	
	@AfterMethod(alwaysRun=true)
	public void ChromeDriverKill() {
		driver.quit();
	}
}