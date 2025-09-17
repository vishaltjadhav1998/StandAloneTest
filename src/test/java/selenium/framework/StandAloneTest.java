package selenium.framework;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class StandAloneTest {

	public static void main(String[] args) throws IOException {

		String item = "ZARA COAT 3";
		String country = "India";
		String user = "vishaljd@gmail.com";
		String password = "Vishal@1998";
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/client");
		
		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

		driver.findElement(By.id("userEmail")).sendKeys(user);
		driver.findElement(By.id("userPassword")).sendKeys(password);
		driver.findElement(By.id("login")).click();

		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.cssSelector(".toast-title"))));
		Assert.assertEquals(driver.findElement(By.cssSelector(".toast-title")).getText(), "Login Successfully");

		// Select Product to add to cart
		List<WebElement> products = driver.findElements(By.className("col-lg-4"));

		for (WebElement product : products) {

			String name = product.findElement(By.cssSelector("h5[style='text-transform: uppercase;']")).getText();

			if (name.equals(item)) {

				product.findElement(By.cssSelector("button[style='float: right;']")).click();
			}

		}

		Assert.assertEquals(driver.findElement(By.className("toast-message")).getText(), "Product Added To Cart");

		driver.findElement(By.cssSelector("button[routerlink='/dashboard/cart']")).click();

		// Click on buy on Selected product
		List<WebElement> productsInCart = driver.findElements(By.className("cartWrap"));

		for (WebElement productInCart : productsInCart) {

			String prod = productInCart.findElement(By.cssSelector(".cartSection h3")).getText();

			if (prod.equals(item)) {

				productInCart.findElement(By.className("btn-primary")).click();
			}
		}

		// Select Country from dropdown 
		driver.findElement(By.cssSelector("input[placeholder='Select Country']")).sendKeys(country);

		List<WebElement> countries = driver.findElements(By.className("list-group-item"));

		for (WebElement count : countries) {

			String countryName = count.getText();

			if (countryName.equals("India")) {
				
				count.click();
			}
		}
		
		driver.findElement(By.className("action__submit")).click();
		
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.className("toast-bottom-right")));
		
		String orderPlaced = driver.findElement(By.className("toast-bottom-right")).getText();
		
		Assert.assertEquals(orderPlaced, "Order Placed Successfully");
		
		String orderID = driver.findElement(By.cssSelector("label[class='ng-star-inserted']")).getText();
		
		driver.findElement(By.className("btn-primary")).click();

		driver.findElement(By.xpath("//i[@class='fa fa-sign-out']/parent::button")).click();

		Assert.assertEquals(driver.findElement(By.className("toast-success")).getText(), "Logout Successfully");
		
		driver.quit();
		
		System.out.println("Test is passed");

	}

}
