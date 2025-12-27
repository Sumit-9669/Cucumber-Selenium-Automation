package stepdefinitions;

import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutSteps {

	WebDriver driver;

	@Given("user is on the home page")
	public void user_is_on_the_home_page() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://localhost/ecomm");
	}

	@When("user clicks on Add to Cart")
	public void user_clicks_on_add_to_cart() {
		driver.findElement(By.id("essenceCartBtn")).click();
	}

	@When("user clicks on Checkout")
	public void user_clicks_on_checkout() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".right-side-cart-area.cart-on")));

		WebElement checkoutBtn = driver.findElement(By.cssSelector("a.btn.essence-btn[href='checkout.html']"));

  		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", checkoutBtn);
	}

	@When("user enters billing address details")
	public void user_enters_billing_address_details() {
		driver.findElement(By.id("first_name")).sendKeys("Sumit");
		driver.findElement(By.id("last_name")).sendKeys("sumit@test.com");
		driver.findElement(By.id("street_address")).sendKeys("Mumbai");
	}

	@Then("user clicks on Place Order")
	public void user_clicks_on_place_order() {
		driver.findElement(By.xpath("//a[normalize-space()='Place Order']")).click();
		driver.quit();
	}
}
