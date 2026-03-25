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
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;



public class BaseClass {
	public static WebDriver driver;
	public Logger logger;
	public Properties p;
	
	@BeforeClass(groups= {"sanity","Regression","master"})
	@Parameters({"os","browser"})
	public void setup(String os,String br) throws InterruptedException, IOException {
		
		//loading property file
		p=new Properties();
		FileReader file=new FileReader("./src//test//resources/config.properties");
		
		p.load(file);
		
		
		logger=LogManager.getLogger(this.getClass());
		
		if(p.getProperty("execution_env").equalsIgnoreCase("remote")) {
			
			DesiredCapabilities cap=new DesiredCapabilities();
			if(os.equalsIgnoreCase("windows")) {
				cap.setPlatform(Platform.WIN11);
			}
			else if(os.equalsIgnoreCase("mac")) {
				cap.setPlatform(Platform.MAC);
			}
			else if(os.equalsIgnoreCase("linux")) {
				cap.setPlatform(Platform.LINUX);
			}
			else 
			{
				System.out.println("No matching OS");
				return;
			}
			//browser
			switch(br.toLowerCase()) {
			case "chrome":cap.setBrowserName("chrome");break;
			case "edge":cap.setBrowserName("MicrosoftEdge"); break;
			case "firefox":cap.setBrowserName("firefox"); break;
			default:System.out.println("Invalid browser");return;
			}
			driver=new RemoteWebDriver(new URL("http://192.168.200.1:4444/wd/hub"),cap);
			
			
			
			
			
			
		}
		if(p.getProperty("execution_env").equalsIgnoreCase("local")) {
		switch(br.toLowerCase()) {
		case "chrome":driver=new ChromeDriver();
		       		  break;
		case "edge":driver=new EdgeDriver();
					break;
		case "firefox":driver=new FirefoxDriver();
						break;
		default:System.out.println("Invalid browser name....");
					return;
		
		}
		}
		driver.manage().deleteAllCookies();
		driver.get(p.getProperty("appURL"));   //getting value from propery file
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().window().maximize();
		
	}
	@AfterClass(groups= {"sanity","Regression","master"})
	public void tearDown() {
		driver.quit();
		
	}
	public String randomeString() {
		String generatedstring= RandomStringUtils.randomAlphabetic(5);
		return generatedstring;
		
	}
	public String randomeNumber() {
		String generatedstring= RandomStringUtils.randomNumeric(5);
		return generatedstring;
		
	}
	public String randomeAlphanumeric() {
		String generatedstring= RandomStringUtils.randomAlphabetic(3);
		String generatednumber= RandomStringUtils.randomNumeric(3);
		return (generatedstring+generatednumber);
		
		
	}
	public String captureScreen(String tname) throws IOException{
		String timeStamp=new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
	TakesScreenshot takesScreenshot=(TakesScreenshot) driver;
	File sourceFile=takesScreenshot.getScreenshotAs(OutputType.FILE);
	String targetFilePath=System.getProperty("user.dir")+"\\screenshots"+tname+"_"+timeStamp;
	File targetFile=new File(targetFilePath);
	sourceFile.renameTo(targetFile);
	return targetFilePath;
	}

}
