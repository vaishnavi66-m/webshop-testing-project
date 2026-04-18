package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ComputersPage {

	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;
	Actions actions;

	public ComputersPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		js = (JavascriptExecutor) driver;
		actions = new Actions(driver);
	}

	@FindBy(xpath = "//a[@href='/computers']")
	WebElement comp;

	@FindBy(xpath = "//a[@href='/desktops']")
	WebElement desktops;

	@FindBy(xpath = "//a[@href='/notebooks']")
	WebElement notebooks;

	@FindBy(xpath = "//a[@href='/accessories']")
	WebElement accessories;

	@FindBy(xpath = "//select[@name='products-orderby']")
	WebElement sort;

	@FindBy(xpath = "//select[@name='products-pagesize']")
	WebElement size;

	@FindBy(xpath = "//select[@name='products-viewmode']")
	WebElement view;

	@FindBy(id = "add-to-cart-button-75")
	WebElement cart;

	@FindBy(xpath = "//input[@class='qty-input']")
	WebElement quantity;
	
	@FindBy(xpath = "//input[@value='Add to cart']")
	WebElement nAddCart;

	// -------- Highlight Element --------

	public void highlightElement(WebElement element) {

		js.executeScript("arguments[0].style.border='3px solid red'", element);

		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		js.executeScript("arguments[0].style.border=''", element);
	}

	// -------- Click Utility --------

	public void clickElement(WebElement element) {
		wait.until(ExpectedConditions.visibilityOf(element));
		wait.until(ExpectedConditions.elementToBeClickable(element));
		highlightElement(element);
		element.click();
	}

	// -------- Hover Utility --------

	public void hoverElement(WebElement element) {
		wait.until(ExpectedConditions.visibilityOf(element));
		highlightElement(element);
		actions.moveToElement(element).perform();
	}

	// -------- Dropdown Utility --------

	public void selectDropdown(WebElement element, String text) {
		wait.until(ExpectedConditions.visibilityOf(element));
		highlightElement(element);
		Select s = new Select(element);
		s.selectByVisibleText(text);
	}

	// -------- Navigation Methods --------

	public void clickDesktops() {
		hoverElement(comp);
		clickElement(desktops);
	}

	public void clickNotebooks() {
		hoverElement(comp);
		clickElement(notebooks);
	}

	public void clickAccessories() {
		hoverElement(comp);
		clickElement(accessories);
	}

	// -------- Filters --------

	public void sortBy(String option) {
		selectDropdown(sort, option);
	}

	public void selectSize(String option) {
		selectDropdown(size, option);
	}

	public void viewAs(String option) {
		selectDropdown(view, option);
	}

	// -------- Select Product --------

	public void order(String productName) {
		WebElement product = driver.findElement(By.linkText(productName));
		clickElement(product);
	}

	// -------- Configure Product --------

	public void orderType() {

		WebElement p = driver.findElement(By.xpath("//input[@value='96']"));
		WebElement r = driver.findElement(By.xpath("//input[@value='100']"));
		WebElement h = driver.findElement(By.xpath("//input[@value='102']"));
		WebElement s = driver.findElement(By.xpath("//input[@value='108']"));

		clickElement(p);
		clickElement(r);
		clickElement(h);
		clickElement(s);

		wait.until(ExpectedConditions.visibilityOf(quantity));
		highlightElement(quantity);
//		quantity.clear();
//		quantity.sendKeys("1");
	}

	// -------- Add To Cart --------
	
	public void naddToCart() {
		clickElement(nAddCart);
	}

	public void addToCart() {
		clickElement(cart);
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}