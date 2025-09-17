package practice.selenium;

import java.awt.Desktop.Action;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Waits {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		try {
		driver.findElement(By.cssSelector("button[type='submit'")).click();
		} catch(Exception e) {
			System.out.println();
		}
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("aaa");
		wait.until(ExpectedConditions.elementToBeClickable(By.className("nav-searchbar")));
		driver.findElement(By.className("nav-searchbar")).click();
		System.out.println("Pass");
		

	}

}
