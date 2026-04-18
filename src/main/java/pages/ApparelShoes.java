package pages;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ApparelShoes {

	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;

	public ApparelShoes(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		js = (JavascriptExecutor) driver;
	}

	@FindBy(linkText = "Apparel & Shoes")
	WebElement apparelShoesMenu;

	@FindBy(linkText = "Blue and green Sneaker")
	WebElement sneakerItem;

	@FindBy(id = "product_attribute_28_7_10")
	WebElement sizeDropdown;

	@FindBy(xpath = "//span[@title='Green']")
	WebElement greenColor;

	@FindBy(xpath = "//input[@value='Add to wishlist']")
	WebElement addToWishlist;

	// -------- Highlight --------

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

		wait.until(ExpectedConditions.elementToBeClickable(element));
		highlightElement(element);
		element.click();
	}

	// -------- Dropdown Utility --------

	public void selectSize(String sizeValue) {

		wait.until(ExpectedConditions.visibilityOf(sizeDropdown));
		highlightElement(sizeDropdown);

		Select select = new Select(sizeDropdown);
		select.selectByVisibleText(sizeValue);
	}

	// -------- Open Apparel Page --------

	public void openApparelShoesPage() {
		clickElement(apparelShoesMenu);
	}

	// -------- Select Sneaker --------

	public void openSneaker() {
		clickElement(sneakerItem);
	}

	// -------- Select Color --------

	public void selectGreenColor() {
		clickElement(greenColor);
	}

	// -------- Add To Wishlist --------

	public void addToWishlist() {
		clickElement(addToWishlist);
	}

	// -------- Complete Flow --------

	public void addSneakerToWishlist() {

		openApparelShoesPage();
		openSneaker();
		selectSize("8");
		selectGreenColor();
		addToWishlist();
	}
}