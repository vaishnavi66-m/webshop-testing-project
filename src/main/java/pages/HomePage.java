package pages;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

	WebDriver driver;
	WebDriverWait wait;

	public HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	@FindBy(linkText = "Log in")
	WebElement login;

	@FindBy(id = "Email")
	WebElement email;

	@FindBy(id = "Password")
	WebElement password;

	@FindBy(xpath = "//input[@value='Log in']")
	WebElement lgnbtn;

	@FindBy(linkText = "Log out")
	WebElement logout;

	@FindBy(id = "topcartlink")
	WebElement cart;

	@FindBy(linkText = "My account")
	WebElement acnt;

	@FindBy(linkText = "Orders")
	WebElement orders;

	@FindBy(linkText = "Addresses")
	WebElement addrs;

	@FindBy(partialLinkText = "Books")
	WebElement books;

	@FindBy(partialLinkText = "Computers")
	WebElement cmptrs;

	@FindBy(partialLinkText = "Gift Cards")
	WebElement gcards;

	@FindBy(xpath = "//a[@href='/apparel-shoes']")
	WebElement as;

	@FindBy(partialLinkText = "Wishlist")
	WebElement wl;

	// ---------- Highlight Element ----------
	public void highlightElement(WebElement element) {

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].style.border='3px solid red'", element);

		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		js.executeScript("arguments[0].style.border=''", element);
	}

	// ---------- Common Click ----------
	public void clickElement(WebElement element) {
		wait.until(ExpectedConditions.visibilityOf(element));
		wait.until(ExpectedConditions.elementToBeClickable(element));
		highlightElement(element);
		element.click();
	}

	// ---------- Common SendKeys ----------
	public void typeText(WebElement element, String text) {
		wait.until(ExpectedConditions.visibilityOf(element));
		highlightElement(element);
		element.clear();
		element.sendKeys(text);
	}

	// ---------- Page Actions ----------

	public void clickBooks() {
		clickElement(books);
	}

	public void clickComputers() {
		clickElement(cmptrs);
	}

	public void clickGiftCards() {
		clickElement(gcards);
	}

	public void clickLogin() {
		clickElement(login);
	}

	public void loginToApp(String mail, String pswd) {
		typeText(email, mail);
		typeText(password, pswd);
		clickElement(lgnbtn);
	}

	public void clickLogout() {
		clickElement(logout);
	}

	public void clickCart() {
		clickElement(cart);
	}

	public void clickAcnt() {
		clickElement(acnt);
	}

	public void clickWishListLink() {
		clickElement(wl);
	}

	public void clickAShoes() {
		clickElement(as);
	}

	public void clickOrders() {
		clickElement(orders);
	}

	public void clickAddress() {
		clickElement(addrs);
	}
}
