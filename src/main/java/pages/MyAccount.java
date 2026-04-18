package pages;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.ConfigProperties;
import utils.ExcelData;

public class MyAccount {

    WebDriver driver;
    WebDriverWait wait;
    ConfigProperties cp;
    ExcelData ed = new ExcelData();

    String newPassword;

    public MyAccount(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @FindBy(linkText = "Addresses")
    WebElement addrsLink;
    
    @FindBy(linkText = "Change password")
    WebElement changePasswordLink;

    @FindBy(id = "OldPassword")
    WebElement oldPassword;

    @FindBy(id = "NewPassword")
    WebElement newPasswordField;

    @FindBy(id = "ConfirmNewPassword")
    WebElement confirmPassword;

    @FindBy(xpath = "//input[@value='Change password']")
    WebElement changePasswordBtn;
    
    public void clickAddressLink() {
    	clickElement(addrsLink);
    }

    public void clickChangePassword() {
        clickElement(changePasswordLink);
    }

    public void enterOldPassword() {
        cp = new ConfigProperties();
        String pswd = cp.getPswd();
        System.out.println("old pswd => "+pswd);
        typeText(oldPassword, pswd);
    }

    public void enterNewPassword() throws Exception {

        ed.loadExcel("NewPasswords");
        newPassword = ed.getStringValue(0, 0);
        System.out.println("EP => "+newPassword);

        typeText(newPasswordField, newPassword);
    }

    public void confirmNewPassword() {
        typeText(confirmPassword, newPassword);
    }

    public void clickChangePasswordButton() throws Exception {

        clickElement(changePasswordBtn);

        wait.until(ExpectedConditions.urlContains("customer"));
        System.out.println("new password => "+newPassword);
        cp.setPswd(newPassword);
        Thread.sleep(3000);
    }

    // ---------- Highlight Element ----------
    public void highlightElement(WebElement element) {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("arguments[0].style.border='3px solid red'", element);

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        js.executeScript("arguments[0].style.border=''", element);
    }

    // ---------- Click Method ----------
    public void clickElement(WebElement element) {

        wait.until(ExpectedConditions.elementToBeClickable(element));
        highlightElement(element);
        element.click();
    }

    // ---------- SendKeys Method ----------
    public void typeText(WebElement element, String text) {

        wait.until(ExpectedConditions.visibilityOf(element));
        highlightElement(element);
        element.clear();
        element.sendKeys(text);
    }
}
