package tests;

import io.qameta.allure.Description;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.*;

import java.time.Duration;
import java.util.HashMap;

public class BaseTest {

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected NewAccountPage newAccountPage;
    protected LoginPage loginPage;
    protected AccountCardPage accountCardPage;
    protected NewContactPage newContactPage;
    protected ContactCardPage contactCardPage;

    @BeforeMethod(alwaysRun = true)
    @Description("Настройка браузера")
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        HashMap<String, Object> chromePrefs = new HashMap<>();
        chromePrefs.put("credentials_enable_service", false);
        chromePrefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", chromePrefs);
        options.addArguments("--incognito");
        options.addArguments("--disable-notification");
        options.addArguments("--disable-popup_blocking");
        options.addArguments("--disable-infobars");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        newAccountPage = new NewAccountPage(driver);
        loginPage = new LoginPage(driver);
        accountCardPage = new AccountCardPage(driver);
        newContactPage = new NewContactPage(driver);
        contactCardPage = new ContactCardPage(driver);
    }

    @AfterMethod(alwaysRun = true)
    @Description("Закрытие браузера")
    public void setDown() {
        driver.quit();
    }
}
