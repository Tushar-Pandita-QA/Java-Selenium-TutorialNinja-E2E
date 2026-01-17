package EntireFlow;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

//class
public class EndToEnd {

	// variable of class
	String url_data = "https://tutorialsninja.com/demo/";

	// Declaring the Driver in global scope
	WebDriver tn = new ChromeDriver();

	// The user will register these credentials every time different
	String register_email = "user" + (int) (Math.random() * 100000) + "@gmail.com";
	String register_pass = "You" + "@" + (int) (Math.random() * 100000);

	// method of that class
	public void flow() throws InterruptedException {
		tn.manage().window().maximize();
		tn.manage().deleteAllCookies();
		tn.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		tn.get(url_data);

		// register users
		tn.findElement(By.xpath("//li[@class='dropdown']")).click();
		tn.findElement(By.linkText("Register")).click();

		tn.findElement(By.id("input-firstname")).sendKeys("Registering-user_Tushar");
		tn.findElement(By.id("input-lastname")).sendKeys("Almost-there_Pandita");

		tn.findElement(By.id("input-email")).sendKeys(register_email);
		tn.findElement(By.id("input-telephone")).sendKeys("9815195544");

		tn.findElement(By.id("input-password")).sendKeys(register_pass);
		tn.findElement(By.id("input-confirm")).sendKeys(register_pass);

		tn.findElement(By.name("newsletter")).click();

		tn.findElement(By.name("agree")).click();

		tn.findElement(By.cssSelector("input[value='Continue']")).click();

		String cong_Mess_1 = tn.findElement(By.xpath("//div[@id='content']/h1")).getText();

		System.out.println(cong_Mess_1);

		System.out.println("--------------------------------------------------------------");

		// search
		WebElement textbar = tn.findElement(By.xpath("//div[@id='search']/input"));
		WebElement searchIcon = tn.findElement(By.xpath("//div[@id='search']/span"));
		textbar.sendKeys("HP");
		searchIcon.click();

		// Clicked on the product that was searched
		tn.findElement(By.xpath("//img[@class='img-responsive']")).click();

		// view the product images
		tn.findElement(By.xpath("//ul[@class='thumbnails']/li")).click();
		Thread.sleep(2000);
		tn.findElement(By.cssSelector("button[title='Next (Right arrow key)']")).click();
		Thread.sleep(2000);
		tn.findElement(By.cssSelector("button[title='Next (Right arrow key)']")).click();
		Thread.sleep(2000);
		tn.findElement(By.cssSelector("button[title='Close (Esc)']")).click();

		// Product Details will be displayed on the console

		String descriptionPrdouct = tn.findElement(By.xpath("//p[contains(text(),'HP LP3065 Flat Panel Monitor')]"))
				.getText();
		System.out.println("Description:" + descriptionPrdouct);

		String branD = tn.findElement(By.linkText("Hewlett-Packard")).getText();
		System.out.println("Brand Name:" + branD);

		String productCod = tn.findElement(By.xpath("//li[text()='Product Code:Product 21']")).getText();
		System.out.println(productCod);

		String availabilitY = tn.findElement(By.xpath("//li[text()='Availability:In Stock']")).getText();
		System.out.println(availabilitY);

		// add to wishLisT
		WebElement wishLisT = tn.findElement(By.xpath("//button[@data-toggle='tooltip'][1]"));
		wishLisT.click();

		System.out.println("--------------------------------------------------------------");

		// explicit wait used because the pop-up message took time
		// WebDriverWait is a class that we used to implement explicit-wait
		// create object of that class and use all the methods inside that class

		WebDriverWait wait = new WebDriverWait(tn, Duration.ofSeconds(10));

		// used methods to implement explicit wait
		WebElement successAlert1 = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.alert-success")));
		String wishListStatus0 = successAlert1.getText();
		System.out.println(wishListStatus0);

		// Add cart
		WebElement deliveryDate = tn.findElement(By.id("input-option225"));
		deliveryDate.clear();
		deliveryDate.sendKeys("2025-12-12");

		WebElement quantity = tn.findElement(By.xpath("//input[@name='quantity']"));

		// clearing the Default values
		quantity.clear();
		quantity.sendKeys("5");

		WebElement addCart = tn.findElement(By.id("button-cart"));
		addCart.click();

		// Use class-based locator instead of text (safer)
		By successAlertLocator = By.cssSelector("div.alert-success.alert-dismissible");

		// Wait up to 15 seconds and handle dynamic changes
		WebDriverWait waitCart = new WebDriverWait(tn, Duration.ofSeconds(15));
		WebElement successAlert2 = waitCart.until(ExpectedConditions.visibilityOfElementLocated(successAlertLocator));

		// Print the success message
		System.out.println(successAlert2.getText());

	}

	public void review() {
		// Write a review

		tn.get("https://tutorialsninja.com/demo/index.php?route=product/product&product_id=47&search=hp");
		tn.manage().window().maximize();
		tn.manage().deleteAllCookies();
		tn.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		tn.findElement(By.xpath("//a[text()='Write a review']")).click();
		WebElement your_name = tn.findElement(By.name("name"));
		WebElement your_review = tn.findElement(By.id("input-review"));

		your_name.clear();
		your_review.clear();

		your_name.sendKeys("User");
		your_review.sendKeys("It's not good for long term usage and batery is draining!");
		tn.findElement(By.xpath("//input[@value='2']")).click();

		WebElement conTin_btn = tn.findElement(By.id("button-review"));
		conTin_btn.click();

		WebDriverWait wait1 = new WebDriverWait(tn, Duration.ofSeconds(10));

		WebElement retrn_mess = wait1
				.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".alert-success")));
		System.out.println(retrn_mess.getText());
	}

	// Main method
	public static void main(String[] args) throws InterruptedException {
		EndToEnd e = new EndToEnd();
		e.flow();
		e.review();
	}

}
