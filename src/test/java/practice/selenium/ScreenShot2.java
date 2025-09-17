package practice.selenium;


import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.apache.commons.io.FileUtils;
import java.io.File;
import java.io.IOException;

public class ScreenShot2 {

    public static void main(String[] args) throws IOException {
	        // Set the path to your WebDriver executable (e.g., chromedriver)
	        //System.setProperty("webdriver.chrome.driver", "path/to/chromedriver"); // Replace with your path
	
	        // Initialize the WebDriver
	        WebDriver driver = new ChromeDriver();
	
	        // Navigate to a website
	        driver.get("https://www.ilovepdf.com/");

	        // Take screenshot
	        File screenshotFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            // Define the destination file path
            File destFile = new File("C:\\Users\\visha\\Downloads\\xyz1.jpg"); // Replace with your desired path and filename

            // Copy the screenshot to the destination file
            FileUtils.copyFile(screenshotFile, destFile);

            System.out.println("Screenshot saved successfully!");


        }
}