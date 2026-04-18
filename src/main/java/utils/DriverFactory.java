package utils;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class DriverFactory {

    ConfigProperties config = new ConfigProperties();
    private ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public WebDriver initDriver() {

        String browser = config.getBrowser().toLowerCase();

        switch (browser) {

            case "chrome":
                driver.set(createChromeDriver());
                break;

            case "firefox":
                driver.set(createFirefoxDriver());
                break;

            case "edge":
                driver.set(createEdgeDriver());
                break;

            default:
                throw new RuntimeException("Browser not supported: " + browser);
        }

        getDriver().manage().window().maximize();

        return getDriver();
    }

    // ---------- Chrome Setup ----------

    private WebDriver createChromeDriver() {

        ChromeOptions options = new ChromeOptions();

        Map<String, Object> prefs = new HashMap<>();

        // Disable notifications
        prefs.put("profile.default_content_setting_values.notifications", 2);

        // Disable Save Address popup
        prefs.put("autofill.profile_enabled", false);
        prefs.put("autofill.address_enabled", false);

        // Disable password save popup
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);

        options.setExperimentalOption("prefs", prefs);

        options.addArguments("--disable-notifications");
        options.addArguments("--disable-infobars");
        options.addArguments("--disable-extensions");
        options.addArguments("--disable-save-password-bubble");

        return new ChromeDriver(options);
    }

    // ---------- Firefox Setup ----------

    private WebDriver createFirefoxDriver() {

        FirefoxOptions options = new FirefoxOptions();
        options.addPreference("dom.webnotifications.enabled", false);

        return new FirefoxDriver(options);
    }

    // ---------- Edge Setup ----------

    private WebDriver createEdgeDriver() {

        EdgeOptions options = new EdgeOptions();
        options.addArguments("--disable-notifications");

        return new EdgeDriver(options);
    }

    // ---------- Driver Getter ----------

    public WebDriver getDriver() {
        return driver.get();
    }
}