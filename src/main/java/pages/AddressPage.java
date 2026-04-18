package pages;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddressPage {

	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;

	public AddressPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		js = (JavascriptExecutor) driver;
	}

	// ---------- Locators ----------

	@FindBy(xpath = "//a[@href='/customer/addresses']")
	WebElement lnkAddresses;

	@FindBy(xpath = "//input[@value='Add new']")
	WebElement btnAddNew;

	@FindBy(id = "Address_FirstName")
	WebElement txtFirstName;

	@FindBy(id = "Address_LastName")
	WebElement txtLastName;

	@FindBy(id = "Address_Email")
	WebElement txtEmail;

	@FindBy(id = "Address_CountryId")
	WebElement drpCountry;

	@FindBy(id = "Address_StateProvinceId")
	WebElement drpState;

	@FindBy(id = "Address_City")
	WebElement txtCity;

	@FindBy(id = "Address_Company")
	WebElement txtCompany;

	@FindBy(id = "Address_Address1")
	WebElement txtAddress1;

	@FindBy(id = "Address_Address2")
	WebElement txtAddress2;

	@FindBy(id = "Address_ZipPostalCode")
	WebElement txtZip;

	@FindBy(id = "Address_PhoneNumber")
	WebElement txtPhone;

	@FindBy(id = "Address_FaxNumber")
	WebElement txtFax;

	@FindBy(xpath = "//input[@value='Save']")
	WebElement btnSave;

	@FindBy(xpath = "//input[@value='Delete']")
	WebElement btnDelete;

	// ---------- Highlight ----------

	public void highlightElement(WebElement element) {

		js.executeScript("arguments[0].style.border='3px solid red'", element);

		try {
			Thread.sleep(800);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		js.executeScript("arguments[0].style.border=''", element);
	}

	// ---------- Click Utility ----------

	public void clickElement(WebElement element) {

		wait.until(ExpectedConditions.elementToBeClickable(element));
		highlightElement(element);
		element.click();
	}

	// ---------- Type Utility ----------

	public void typeText(WebElement element, String text) {

		wait.until(ExpectedConditions.visibilityOf(element));
		highlightElement(element);

		element.clear();
		element.sendKeys(text);
	}

	// ---------- Dropdown Utility ----------

	public void selectDropdown(WebElement element, String value) {

		wait.until(ExpectedConditions.visibilityOf(element));
		highlightElement(element);

		Select select = new Select(element);
		select.selectByVisibleText(value);
	}

	// ---------- Navigation ----------

	public void openAddressesPage() {
		clickElement(lnkAddresses);
	}

	public void clickAddNewAddress() {
		clickElement(btnAddNew);
	}

	// ---------- Address Form ----------

	public void fillAddressForm(String fname, String lname, String email, String country, String state, String city,
			String address, String zip, String phone) {

		typeText(txtFirstName, fname);
		typeText(txtLastName, lname);
		typeText(txtEmail, email);

		selectDropdown(drpCountry, country);
		selectDropdown(drpState, state);

		typeText(txtCity, city);
		typeText(txtAddress1, address);
		typeText(txtZip, zip);
		typeText(txtPhone, phone);
	}

	public void saveAddress() {
		clickElement(btnSave);
	}

	// ---------- Add Address Complete Flow ----------

	public void addNewAddress(String fname, String lname, String email, String country, String state, String city,
			String address, String zip, String phone) {

		clickAddNewAddress();
		fillAddressForm(fname, lname, email, country, state, city, address, zip, phone);
		saveAddress();
	}

	// ---------- Delete Address ----------

	public void deleteAddress() {

		clickElement(btnDelete);
	}

	public void acceptAlert() {

		wait.until(ExpectedConditions.alertIsPresent());

		Alert alert = driver.switchTo().alert();
		System.out.println("Alert: " + alert.getText());

		alert.accept();
	}
}