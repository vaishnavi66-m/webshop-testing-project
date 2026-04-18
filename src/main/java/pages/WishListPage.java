package pages;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WishListPage {

	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;

	public WishListPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		js = (JavascriptExecutor) driver;
	}

	@FindBy(xpath = "//span[text()='Wishlist']")
	WebElement wishList;

	@FindBy(xpath = "//input[@name='addtocart']")
	WebElement selectItemCheckbox;

	@FindBy(xpath = "//input[@value='Add to cart']")
	WebElement addToCartButton;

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

	// -------- Open Wishlist --------

	public void openWishList() {
		clickElement(wishList);
	}

	// -------- Select Wishlist Item --------

	public void selectItem() {
		clickElement(selectItemCheckbox);
	}

	// -------- Move Item To Cart --------

	public void addItemToCart() {
		clickElement(addToCartButton);
	}

	// -------- Complete Flow --------

	public void moveWishListItemToCart() {

		openWishList();
		selectItem();
		addItemToCart();
	}
}