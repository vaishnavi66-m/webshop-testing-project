package pages;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class GiftCardsPage {

	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;

	public GiftCardsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		js = (JavascriptExecutor) driver;
	}

	// -------- Locators --------

	@FindBy(linkText = "Gift Cards")
	WebElement giftCardsMenu;

	@FindBy(xpath = "//img[@title='Show details for $5 Virtual Gift Card']")
	WebElement firstGiftCard;

	@FindBy(id = "giftcard_1_RecipientName")
	WebElement recipientName;

	@FindBy(css = ".recipient-email")
	WebElement recipientEmail;

	@FindBy(id = "giftcard_1_SenderName")
	WebElement senderName;

	@FindBy(id = "giftcard_1_SenderEmail")
	WebElement senderEmail;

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

		wait.until(ExpectedConditions.visibilityOf(element));
		wait.until(ExpectedConditions.elementToBeClickable(element));
		highlightElement(element);
		element.click();
	}

	// -------- Type Utility --------

	public void typeText(WebElement element, String text) {

		wait.until(ExpectedConditions.visibilityOf(element));
		highlightElement(element);

		element.clear();
		element.sendKeys(text);
	}

	// -------- Open Gift Cards --------

	public void openGiftCardsPage() {
		clickElement(giftCardsMenu);
	}

	// -------- Select First Gift Card --------

	public void openFirstGiftCard() {
		clickElement(firstGiftCard);
	}

	// -------- Fill Gift Card Details --------

	public void enterGiftCardDetails(String rName, String rEmail, String sName, String sEmail) {

		typeText(recipientName, rName);
		typeText(recipientEmail, rEmail);
		typeText(senderName, sName);
		typeText(senderEmail, sEmail);
	}

	// -------- Add To Wishlist --------

	public void addToWishlist() {
		clickElement(addToWishlist);
	}

	// -------- Complete Flow --------

	public void addGiftCardToWishlist(String rName, String rEmail, String sName, String sEmail)
			throws InterruptedException {

		openGiftCardsPage();
		openFirstGiftCard();
		enterGiftCardDetails(rName, rEmail, sName, sEmail);
		addToWishlist();
		Thread.sleep(3000);
	}
}