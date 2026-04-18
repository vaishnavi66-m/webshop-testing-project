package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BooksPage {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    public BooksPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        js = (JavascriptExecutor) driver;
    }

    @FindBy(id = "products-viewmode")
    WebElement viewModeDropdown;

    @FindBy(id = "products-orderby")
    WebElement sortByDropdown;

    @FindBy(id = "products-pagesize")
    WebElement displayDropdown;

    @FindBy(css = ".product-title a")
    List<WebElement> bookTitles;

    @FindBy(css = ".product-box-add-to-cart-button")
    List<WebElement> addToCartButtons;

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

        wait.until(ExpectedConditions.elementToBeClickable(element));
        highlightElement(element);
        element.click();
    }

    // -------- Dropdown Utility --------

    public void selectDropdown(WebElement element, String value) {

        wait.until(ExpectedConditions.visibilityOf(element));
        highlightElement(element);

        Select select = new Select(element);
        select.selectByVisibleText(value);
    }

    // -------- Sort Books --------

    public void sortBooks(String sortOption) {
        selectDropdown(sortByDropdown, sortOption);
    }

    // -------- Change Display Count --------

    public void changeDisplayCount(String number) {
        selectDropdown(displayDropdown, number);
    }

    // -------- Select View Mode --------

    public void selectViewMode(String mode) {
        selectDropdown(viewModeDropdown, mode);
    }

    // -------- Print All Books --------

//    public void printAllBooks() {
//
//        wait.until(ExpectedConditions.visibilityOfAllElements(bookTitles));
//
//        for (WebElement book : bookTitles) {
//            highlightElement(book);
//            System.out.println(book.getText());
//        }
//    }

    // -------- Add First Book --------

//    public void addFirstBookToCart() {
//
//        wait.until(ExpectedConditions.visibilityOfAllElements(addToCartButtons));
//
//        WebElement firstBook = addToCartButtons.get(0);
//        clickElement(firstBook);
//    }

    // -------- Add Book By Index --------

    public void addBookToCart(int index) {

        wait.until(ExpectedConditions.visibilityOfAllElements(addToCartButtons));

        if (index < addToCartButtons.size()) {

            WebElement book = addToCartButtons.get(index);
            clickElement(book);
        }
    }

    // -------- Open Book --------

    public BooksDetailsPage openBook(String bookName) {

        wait.until(ExpectedConditions.visibilityOfAllElements(bookTitles));

        for (WebElement book : bookTitles) {

            if (book.getText().equalsIgnoreCase(bookName)) {

                clickElement(book);
                break;
            }
        }

        return new BooksDetailsPage(driver);
    }
}