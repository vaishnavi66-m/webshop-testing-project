//package pages;
//
//import java.time.Duration;
//
//import org.openqa.selenium.JavascriptExecutor;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.FindBy;
//import org.openqa.selenium.support.PageFactory;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.Select;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//public class CheckOut {
//
//	    WebDriver driver;
//	    WebDriverWait wait;
//	    
//	    public CheckOut(WebDriver driver) {
//	        this.driver = driver;
//	        PageFactory.initElements(driver, this);
//	    }
//	  //login
//	    @FindBy(xpath="//a[text()='Log in']") WebElement loginlink;
//	    @FindBy(id="Email")WebElement email;
//	    @FindBy(id="Password")WebElement password;
//	    @FindBy(xpath="//input[@value='Log in']")WebElement loginbtn;
//	    
//	  //checkout
//	    @FindBy(xpath="//span[text()='Shopping cart']") WebElement cart;
//	    @FindBy(id="termsofservice") WebElement agree;
//	    @FindBy(id="checkout") WebElement checkout;
//	    
//	    //billing address
//	    @FindBy(id="BillingNewAddress_CountryId")WebElement country;
//	    @FindBy(id="BillingNewAddress_StateProvinceId")WebElement state;
//	    @FindBy(id="BillingNewAddress_City")WebElement city;
//	    @FindBy(id="BillingNewAddress_Address1")WebElement address1;
//	    @FindBy(id="BillingNewAddress_ZipPostalCode")WebElement zipcode;
//	    @FindBy(id="BillingNewAddress_PhoneNumber")WebElement phone;
//	    @FindBy(xpath="//input[@onclick='Billing.save()']")WebElement continuebtn;
//	    
//	    //shopping address
//	    @FindBy(id="shipping-address-select")WebElement shippingAddress;
//	    @FindBy(xpath="//input[@onclick='Shipping.save()']") WebElement shippingContinue;
//	    
//	    //shipping method
//	    @FindBy(id="shippingoption_0") WebElement ground;
//	    @FindBy(xpath="//input[@onclick='ShippingMethod.save()']")WebElement shippingMethodContinue;
//	    
//	    //payment
//	    @FindBy(id="paymentmethod_0")WebElement cod;
//	    @FindBy(xpath="//input[@onclick='PaymentMethod.save()']") WebElement paymentContinue;
//	    
//	    //payment info
//	    @FindBy(xpath="//input[@onclick='PaymentInfo.save()']")
//	    WebElement paymentInfoContinue;
//	    
//	    //conform
//	    @FindBy(xpath="//input[@onclick='ConfirmOrder.save()']")
//	    WebElement confirmOrder;
//	    
//	    //success
//	    @FindBy(xpath="//div[@class='buttons']//input[@value='Continue']")
//	    WebElement continueBtn;
//
//
//	 // Highlight method
//	    public void highlight(WebElement element)
//	    {
//	        JavascriptExecutor js = (JavascriptExecutor) driver;
//	        js.executeScript(
//	            "arguments[0].style.border='3px solid blue';", 
//	            element);
//	    }
//	    
//	    public void clickLogin() {
//	    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//	    	highlight(loginlink);
//	        loginlink.click();
//	        highlight(email);
//	        email.sendKeys("varshaarraram@gmail.com");
//	        highlight(password);
//	        password.sendKeys("varsha@123");
//	        highlight(loginbtn);
//	        loginbtn.click();
//
//	    }
//	    
//	    public void checkout() {
//	    	
//	    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//	    	highlight(cart);
//	    	cart.click();
//	    	highlight(agree);
//	    	agree.click();
//	    	highlight(checkout);
//	    	checkout.click();
//	    	
//	    }
//	    public void bill() {
////	    	wait = new WebDriverWait(driver, Duration.ofSeconds(10));
////	    	Select s = new Select(country);
////	        s.selectByVisibleText("India");
////	        
////	        Select s1 = new Select(state);
////	        s1.selectByVisibleText("Other (Non US)");
////	        
////	        city.sendKeys("sangareddy");
////	        address1.sendKeys("sangareddy");
////	        zipcode.sendKeys("502001");
////	        phone.sendKeys("9876543211");
//	    	highlight(continuebtn);
//	        continuebtn.click();
//	    }
//	    public void address() {
//	    	wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//	    	Select s = new Select(shippingAddress);
//	        s.selectByIndex(0); 
//	        highlight(shippingContinue);
//	        shippingContinue.click();
//	    }
//	    public void shipping() {
//	    	wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//	    	highlight(ground);
//	    	ground.click();   
//	    	highlight(shippingMethodContinue);
//	        shippingMethodContinue.click();
//	    }
//	    public void payment() {
//	    	wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//	    	highlight(cod);
//	    	cod.click();   
//	    	highlight(paymentContinue);
//	        paymentContinue.click();
//	    	highlight(paymentInfoContinue);
//	        paymentInfoContinue.click();
//
//	    }
//	    public void confirmOrder() {
//	    	wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//	    	highlight(confirmOrder);
//	        confirmOrder.click();
//
//	    }
//	    public void clickContinue() {
//	    	wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//	    	highlight(continueBtn);
//
//	        wait.until(ExpectedConditions.elementToBeClickable(continueBtn)).click();
//	    }
//}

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

public class CheckOut {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    public CheckOut(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        js = (JavascriptExecutor) driver;
    }

    // ---------- Login ----------

    @FindBy(linkText = "Log in")
    WebElement loginLink;

    @FindBy(id = "Email")
    WebElement email;

    @FindBy(id = "Password")
    WebElement password;

    @FindBy(css = "input[value='Log in']")
    WebElement loginBtn;

    // ---------- Cart ----------

    @FindBy(xpath = "//span[text()='Shopping cart']")
    WebElement cart;

    @FindBy(id = "termsofservice")
    WebElement agreeTerms;

    @FindBy(id = "checkout")
    WebElement checkoutBtn;

    // ---------- Billing ----------

    @FindBy(xpath = "(//input[@value='Continue'])[1]")
    WebElement billingContinue;

    // ---------- Shipping Address ----------

    @FindBy(id = "shipping-address-select")
    WebElement shippingAddress;

    @FindBy(xpath = "//input[@onclick='Shipping.save()']")
    WebElement shippingContinue;

    // ---------- Shipping Method ----------

    @FindBy(xpath = "//input[@onclick='ShippingMethod.save()']")
    WebElement shippingMethodContinue;

    // ---------- Payment ----------

    @FindBy(xpath = "//input[@onclick='PaymentMethod.save()']")
    WebElement paymentMethodContinue;

    @FindBy(xpath = "//input[@onclick='PaymentInfo.save()']")
    WebElement paymentInfoContinue;

    // ---------- Confirm ----------

    @FindBy(xpath = "//input[@onclick='ConfirmOrder.save()']")
    WebElement confirmOrderBtn;

    // ---------- Success ----------

    @FindBy(xpath = "//div[@class='buttons']//input[@value='Continue']")
    WebElement successContinue;

    // ---------- Utility Methods ----------

    public void highlight(WebElement element) {
        js.executeScript("arguments[0].style.border='3px solid blue'", element);
    }

    public void click(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
        highlight(element);
        element.click();
    }

    public void type(WebElement element, String text) {
        wait.until(ExpectedConditions.visibilityOf(element));
        highlight(element);
        element.clear();
        element.sendKeys(text);
    }

    public void selectByText(WebElement element, String text) {
        wait.until(ExpectedConditions.visibilityOf(element));
        highlight(element);
        new Select(element).selectByVisibleText(text);
    }

    // ---------- Login ----------

    public void login(String mail, String pwd) {
        click(loginLink);
        type(email, mail);
        type(password, pwd);
        click(loginBtn);
    }

    // ---------- Open Cart ----------

    public void openCart() {
        click(cart);
        click(agreeTerms);
        click(checkoutBtn);
    }

    // ---------- Billing ----------

    public void billingAddress() {
        click(billingContinue);
    }

    // ---------- Shipping Address ----------

    public void shippingAddress() {
        wait.until(ExpectedConditions.visibilityOf(shippingAddress));
        new Select(shippingAddress).selectByIndex(1);
        click(shippingContinue);
    }

    // ---------- Shipping Method ----------

    public void shippingMethod() {
        click(shippingMethodContinue);
    }

    // ---------- Payment ----------

    public void payment() {
        click(paymentMethodContinue);
        
        click(paymentInfoContinue);
    }

    // ---------- Confirm Order ----------

    public void confirmOrder() {
        click(confirmOrderBtn);
    }

    // ---------- Continue After Success ----------

    public void finishOrder() {
        click(successContinue);
    }
}