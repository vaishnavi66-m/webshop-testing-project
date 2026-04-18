package pages;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BooksDetailsPage {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    public BooksDetailsPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver,this);

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        js = (JavascriptExecutor) driver;
    }

    // Book title
    @FindBy(css = ".product-name h1")
    WebElement bookTitle;

    // Quantity field
    @FindBy(css = "input[id^='addtocart_'][id$='_EnteredQuantity']")
    WebElement quantityBox;

    // Add to cart button
    @FindBy(css = "input[id^='add-to-cart-button']")
    WebElement addToCartButton;

    // -------- Highlight Element --------

    public void highlightElement(WebElement element){

        js.executeScript("arguments[0].style.border='3px solid red'", element);

        try{
            Thread.sleep(1000);
        } catch (InterruptedException e){
            e.printStackTrace();
        }

        js.executeScript("arguments[0].style.border=''", element);
    }

    // -------- Type Utility --------

    public void typeText(WebElement element, String text){

        wait.until(ExpectedConditions.visibilityOf(element));
        highlightElement(element);

        element.clear();
        element.sendKeys(text);
    }

    // -------- Click Utility --------

    public void clickElement(WebElement element){

        wait.until(ExpectedConditions.elementToBeClickable(element));
        highlightElement(element);

        element.click();
    }

    // -------- Get Book Title --------

    public String getBookTitle(){

        wait.until(ExpectedConditions.visibilityOf(bookTitle));
        highlightElement(bookTitle);

        return bookTitle.getText();
    }

    // -------- Add Book To Cart --------

    public void addBookToCart(String qty){

        typeText(quantityBox, qty);
        clickElement(addToCartButton);
    }
}