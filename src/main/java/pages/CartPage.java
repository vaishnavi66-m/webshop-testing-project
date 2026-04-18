//package pages;
//
//import java.util.List;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.FindBy;
//import org.openqa.selenium.support.PageFactory;
//import org.openqa.selenium.support.ui.Select;
//
//public class CartPage {
//	WebDriver driver;
//	JavascriptExecutor js;
//
//	public CartPage(WebDriver driver) {
//		this.driver = driver;
//		PageFactory.initElements(driver, this);
//		js = (JavascriptExecutor) driver;
//	}
//
//	@FindBy(xpath = "//span[text()='Shopping cart']")
//	WebElement scart;
//	@FindBy(xpath = "//select[@class='country-input']")
//	WebElement country;
//	@FindBy(xpath = "//select[@class='state-input']")
//	WebElement state;
//	@FindBy(xpath = "//input[@class='zip-input']")
//	WebElement zip;
//	@FindBy(xpath = "//input[@name='estimateshipping']")
//	WebElement se;
//	@FindBy(xpath = "//button[@id='checkout']")
//	WebElement cko;
//	@FindBy(xpath = "//input[@id='termsofservice']")
//	WebElement ts;
//	
//	List<WebElement> cart = driver.findElements(By.xpath("//tr[@class='cart-item-row']"));
//	
//
//	public void highlightElement(WebElement element) {
//		js.executeScript("arguments[0].style.border='3px solid red'", element);
//	}
//
//	public void shoppingcart() {
//		scart.click();
//	}
//
//	public void shipping(String c, String s, String zc) {
//		Select s1 = new Select(country);
//		Select s2 = new Select(state);
//		highlightElement(country);
//		s1.deselectByVisibleText(c);
//		highlightElement(state);
//		s2.selectByVisibleText(s);
//		highlightElement(zip);
//		zip.sendKeys(zc);
//		se.click();
//	}
//
//	public void checkout() {
//		ts.click();
//		cko.click();
//	}
//}

package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import utils.ExcelData;
import utils.ScreenShots;

public class CartPage {
	WebDriver driver;
	JavascriptExecutor js;
	ScreenShots ss;

	public CartPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		js = (JavascriptExecutor) driver;
	}

	@FindBy(xpath = "//span[text()='Shopping cart']")
	WebElement scart;

	@FindBy(xpath = "//select[@class='country-input']")
	WebElement country;

	@FindBy(xpath = "//select[@class='state-input']")
	WebElement state;

	@FindBy(xpath = "//input[@class='zip-input']")
	WebElement zip;

	@FindBy(xpath = "//input[@name='estimateshipping']")
	WebElement se;

	@FindBy(xpath = "//button[@id='checkout']")
	WebElement cko;

	@FindBy(xpath = "//input[@id='termsofservice']")
	WebElement ts;

	// Cart items
	@FindBy(xpath = "//tr[@class='cart-item-row']")
	List<WebElement> cart;
	
	@FindBy(xpath="//div[contains(@class,'estimate-shipping')]")
	WebElement estimateShippingCard;

	public void highlightElement(WebElement element) {
		js.executeScript("arguments[0].style.border='3px solid red'", element);
	}

	public void shoppingcart() {
		scart.click();
	}

	public void shipping(String c, String s, String zc) throws Exception {
		Select s1 = new Select(country);
		Select s2 = new Select(state);

		highlightElement(country);
		s1.selectByVisibleText(c);

		highlightElement(state);
		s2.selectByVisibleText(s);

		highlightElement(zip);
		zip.sendKeys(zc);

		se.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		ss = new ScreenShots();
		ss.takeScreenshot(driver, "shippingCard");
		
		
	}

	public void checkout() {
		ts.click();
		cko.click();
	}

	// NEW METHOD : Write cart items into Excel
	public void writeCartItemsToExcel() throws Exception {

		ExcelData excel = new ExcelData();
		excel.loadExcel("Cart");

		if (!cart.isEmpty()) {
			int row = 1;
			for (WebElement item : cart) {

				String name = item.findElement(By.cssSelector(".product-name")).getText();
				String price = item.findElement(By.cssSelector(".product-unit-price")).getText();
				String qty = item.findElement(By.cssSelector(".qty-input")).getAttribute("value");
				String total = item.findElement(By.cssSelector(".product-subtotal")).getText();

				excel.setStringValue(row, 0, name);
				excel.setStringValue(row, 1, price);
				excel.setStringValue(row, 2, qty);
				excel.setStringValue(row, 3, total);

				row++;
			}
		}else {
			System.out.println("No items added to cart");
		}
	}
}