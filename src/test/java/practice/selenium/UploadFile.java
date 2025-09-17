package practice.selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class UploadFile {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/upload");
		driver.manage().window().maximize();
		WebElement button = driver.findElement(By.id("file-upload"));
		String filePath = "C:\\Users\\visha\\Downloads\\abc.jpg";
		button.sendKeys(filePath);
		driver.findElement(By.id("file-submit")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//div[@id='content']/div/h3")));
		//body/div[2]/div/div/h3
		//div[@class='example']/h3
		String mess = driver.findElement(By.xpath("//div[@id='content']/div/h3")).getText();
		Assert.assertEquals(mess, "File Uploaded!");
		
		
		
	}

}
