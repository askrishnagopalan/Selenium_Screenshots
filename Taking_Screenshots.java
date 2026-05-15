package takingscreenshots;
import java.io.File;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
public class Taking_Screenshots {
public static void main(String[] args) throws Throwable {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	driver.get("https://www.amazon.in/");
	// Timestamp for screenshots to avoid file overwrite
	//Gets current system date and time.
	LocalDateTime now = LocalDateTime.now();
	//Defines how date/time should appear.
	DateTimeFormatter format = DateTimeFormatter.ofPattern("dd_MM_yyyy_HH_mm_ss");
	//Converts current date-time into formatted string.
	String timestamp = now.format(format);
	Thread.sleep(9000);
	//Step1:taking screenshot
	//Convert WebDriver reference into TakesScreenshot reference to access screenshot methods.
	TakesScreenshot ts=(TakesScreenshot)driver;
	//Step2:store in temporary folder
	//This line captures the screenshot and stores it temporarily as a file.
	File temp=ts.getScreenshotAs(OutputType.FILE);
			/*Other possible types:
					OutputType.FILE
					OutputType.BYTES
					OutputType.BASE64*/
	//Step3: Create destination file path
	File per=new File("./ScreenShots/amazon"+timestamp+".png");
	//Step4:copying from temporary  to file storage 
	FileHandler.copy(temp, per);
	/*FileHandler is a Selenium utility class used for:
		Copying files
		Creating directories
		Deleting files
		Most commonly used for screenshots.*/
	
	//TAKING THE SCREENSHOT OF WEBELEMENT CART BUTTON OF AMAZON
	//step1:finding the element in DOM
	WebElement cart=driver.findElement(By.id("nav-cart"));
	//Step2:store in temporary folder
	//This line captures the screenshot and stores it temporarily as a file.
	File tempwe=cart.getScreenshotAs(OutputType.FILE);
			/*Other possible types:
			OutputType.FILE
			OutputType.BYTES
			OutputType.BASE64*/
	//Step3: Create destination file path
	File perwe=new File("./ScreenShots/amazoncart"+timestamp+".png");
	//Step4:copying from temporary  to file storage 
	FileHandler.copy(tempwe, perwe);
	/*FileHandler is a Selenium utility class used for:
	Copying files
	Creating directories
	Deleting files
	Most commonly used for screenshots.*/
}
}
