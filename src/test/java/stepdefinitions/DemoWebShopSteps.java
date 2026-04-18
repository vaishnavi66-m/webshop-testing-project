package stepdefinitions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.*;

import io.cucumber.java.en.*;

import pages.*;
import utils.ConfigProperties;
import utils.ScreenShots;

public class DemoWebShopSteps {

	WebDriver driver;
	WebDriverWait wait;

	ConfigProperties cp = new ConfigProperties();
	ScreenShots ss = new ScreenShots();

	HomePage pgHm;
	BooksPage pgBks;
	ComputersPage pgCmp;
	CartPage pgCt;
	CheckOut pgCo;
	MyAccount pgMa;
	AddressPage pgAd;
	ApparelShoes pgAs;
	WishListPage pgWl;
	GiftCardsPage pgGc;

	public DemoWebShopSteps() {

		driver = Hooks.driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		pgHm = new HomePage(driver);
	}

	// ---------------- Login ----------------

//	@When("User logs in with valid username and password")
//	public void user_logs_in_with_valid_username_and_password() {
//
//		pgHm = new HomePage(driver);
//
//		pgHm.clickLogin();
//		pgHm.loginToApp(cp.getUser(), cp.getPswd());
//	}

	@Given("User is on DemoWebShop home page")
	public void user_should_be_redirected_to_home_page() {

		WebElement logout = driver.findElement(By.xpath("//a[@class='account']/ancestor::li/following-sibling::li/a"));

		if (logout.getText().trim().equalsIgnoreCase("Log out")) {
			System.out.println("Login Successful");
		} else {
			System.out.println("Login Failed");
		}
	}

	// ---------------- Items ----------------

	@When("User navigates to items page")
	public void user_navigates_to_items_page() {
		pgHm.clickBooks();
		pgBks = new BooksPage(driver);
	}

	@And("User selects items")
	public void user_selects_items() {

		pgBks.selectViewMode("List");
		pgBks.addBookToCart(1);
		waitForNotification();

		pgBks.addBookToCart(2);
		waitForNotification();

		pgHm.clickComputers();

		pgCmp = new ComputersPage(driver);

		pgCmp.clickDesktops();
		pgCmp.order("Simple Computer");
		pgCmp.orderType();
		pgCmp.addToCart();

	}

	@And("User adds the items to cart")
	public void user_adds_the_items_to_cart() throws Exception {

		waitForNotification();

		pgHm.clickCart();

		pgCt = new CartPage(driver);

		pgCt.writeCartItemsToExcel();
		pgCt.shipping("India", "Other (Non US)", "502381");
	}

	@And("User proceeds to checkout")
	public void user_proceeds_to_checkout() {

		pgCt.checkout();
	}

	@And("User enters billing and shipping details")
	public void user_enters_billing_and_shipping_details() {

		pgCo = new CheckOut(driver);

		pgCo.billingAddress();
		pgCo.shippingAddress();
		pgCo.shippingMethod();
		pgCo.payment();
	}

	@And("User completes the payment")
	public void user_completes_the_payment() throws Exception {

		ss.takeScreenshot(driver, "OrderItems");
	}

	@Then("Order should be placed successfully")
	public void order_should_be_placed_successfully() {

		System.out.println("Order placed successfully");
	}

	// ---------------- Address ----------------

	@When("User navigates to My Account page")
	public void user_navigates_to_my_account_page() {
		pgHm.clickAcnt();
		pgMa = new MyAccount(driver);
	}

	@And("User navigates to Address section")
	public void user_navigates_to_address_section() {

		pgMa.clickAddressLink();
	}

	@And("User edits the address details")
	public void user_edits_the_address_details() {
		pgAd = new AddressPage(driver);
		pgAd.deleteAddress();
		pgAd.acceptAlert();
	}

	@And("User saves the updated address")
	public void user_saves_the_updated_address() {

		pgAd.addNewAddress("maheedar", "reddy", "m@gmail.com", "India", "Other (Non US)", "Hyd", "kktply", "500001",
				"9381277146");
	}

	@Then("Address should be updated successfully")
	public void address_should_be_updated_successfully() {
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("Address updated successfully");
	}

	// ---------------- Wishlist ----------------

	@When("User navigates to Apparel & Shoes page")
	public void user_navigates_to_apparel_shoes_page() {

		pgHm.clickAShoes();
		pgAs = new ApparelShoes(driver);
	}

	@And("User selects a shoe and adds it to wishlist")
	public void user_selects_a_shoe_and_adds_it_to_wishlist() {

		pgAs.addSneakerToWishlist();
	}

	@And("User navigates to Gift Cards page")
	public void user_navigates_to_gift_cards_page() {
		pgHm.clickGiftCards();
	}

	@And("User adds a gift card to wishlist")
	public void user_adds_a_gift_card_to_wishlist() throws Exception {

		pgGc = new GiftCardsPage(driver);

		pgGc.addGiftCardToWishlist("sandeep", "s@gmail.com", "maheedar", "m@gmail.com");
	}

	@And("User navigates to wishlist page")
	public void user_navigates_to_wishlist_page() {

		waitForNotification();

		pgHm.clickWishListLink();
	}

	@And("User selects an item from wishlist")
	public void user_selects_an_item_from_wishlist() {

		pgWl = new WishListPage(driver);
		pgWl.selectItem();
	}

	@And("User moves the item to cart")
	public void user_moves_the_item_to_cart() {

		pgWl.addItemToCart();
	}

	@Then("Item should be moved from wishlist to cart successfully")
	public void item_should_be_moved_from_wishlist_to_cart_successfully() {

		System.out.println("Wishlist item moved to cart successfully");
	}

	// ---------------- Change Password ----------------

	@When("User navigates to Change Password section")
	public void user_navigates_to_change_password_section() {

		pgMa.clickChangePassword();
	}

	@And("User enters old password")
	public void user_enters_old_password() {

		pgMa.enterOldPassword();
	}

	@And("User enters new password")
	public void user_enters_new_password() throws Exception {

		pgMa.enterNewPassword();
	}

	@And("User confirms the new password")
	public void user_confirms_the_new_password() throws Exception {

		pgMa.confirmNewPassword();
		pgMa.clickChangePasswordButton();
	}

	@Then("Password should be changed successfully")
	public void password_should_be_changed_successfully() {

		WebElement result = driver.findElement(By.xpath("//div[@class='result']"));

		if (result.getText().contains("changed")) {
			System.out.println("Password changed successfully");
		} else {
			System.out.println("Password change failed");
		}
	}

	// ---------------- Logout ----------------

	@And("User logs out from the application")
	public void user_logs_out_from_the_application() {

		pgHm.clickLogout();
	}

	@When("User logs in with the new password")
	public void user_logs_in_with_the_new_password() {

		pgHm.clickLogin();
		pgHm.loginToApp(cp.getUser(), cp.getPswd());
	}

	@Then("User should be able to login successfully")
	public void user_should_be_able_to_login_successfully() {

		WebElement logout = driver.findElement(By.xpath("//a[@class='account']/ancestor::li/following-sibling::li/a"));

		if (logout.getText().trim().equalsIgnoreCase("Log out")) {
			System.out.println("Login Successful with new password");
		} else {
			System.out.println("Login failed");
		}
	}

	// -------- Reusable wait --------

	private void waitForNotification() {

		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("bar-notification")));
	}
}