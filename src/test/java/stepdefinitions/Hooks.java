package stepdefinitions;

import java.time.Duration;

import org.openqa.selenium.WebDriver;

import io.cucumber.java.AfterAll;
import io.cucumber.java.BeforeAll;

import pages.HomePage;
import utils.ConfigProperties;
import utils.DriverFactory;

public class Hooks {

    public static WebDriver driver;

    static ConfigProperties cp = new ConfigProperties();
    static DriverFactory df = new DriverFactory();
    static HomePage pgHm;

    @BeforeAll
    public static void setup() {

        driver = df.initDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get(cp.getUrl());

        pgHm = new HomePage(driver);

        pgHm.clickLogin();
        pgHm.loginToApp(cp.getUser(), cp.getPswd());

        System.out.println("Browser opened and login done once");
    }

    @AfterAll
    public static void tearDown() {

        if (driver != null) {
            driver.quit();
        }

        System.out.println("Browser closed after all scenarios");
    }
}