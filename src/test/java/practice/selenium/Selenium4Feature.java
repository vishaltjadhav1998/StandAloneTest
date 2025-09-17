package practice.selenium;

import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.testng.Assert;

public class Selenium4Feature {

	public static void main(String[] args) throws IOException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.ilovepdf.com/");
		driver.manage().window().maximize();
		
		//RelativeLocators
		driver.findElement(RelativeLocator.with(By.tagName("a")).toLeftOf(By.className("btn--sm"))).click();
		String name = driver.findElement(RelativeLocator.with(By.tagName("h2")).above(By.cssSelector("a[title='Google']"))).getText();
		System.out.println(name);
		String button = driver.findElement(RelativeLocator.with(By.tagName("a")).near(By.id("loginEmail"))).getText();
		System.out.println(button);
		
		//NewTab/New Window
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.amazon.in/");
		
		Set<String> a = driver.getWindowHandles();
		Iterator<String> it = a.iterator();
		String parent = it.next();
		String child = it.next();
		System.out.println(driver.switchTo().window(parent).getTitle());
		System.out.println(driver.switchTo().window(child).getTitle());
		driver.switchTo().window(parent);
		
		//Screenshot of WebElement
		WebElement img = driver.findElement(By.cssSelector("img[src='/img/ilovepdf.svg']"));
		File source = img.getScreenshotAs(OutputType.FILE);
		File target = new File("C:\\Users\\visha\\Downloads\\abcd.jpg");
		FileUtils.copyFile(source, target);
		
		//Dimention of webelement
		WebElement username = driver.findElement(By.id("loginEmail"));
		WebElement password = driver.findElement(By.id("inputPasswordAuth"));
		System.out.println(username.getRect().getDimension());
		System.out.println(password.getRect().getDimension().getHeight());
		Assert.assertEquals(username.getRect().getDimension().getHeight(), password.getRect().getDimension().getHeight());
		
		
		
		
		
		
	}

}
