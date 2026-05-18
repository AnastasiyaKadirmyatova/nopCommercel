package pages;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;


@Log4j2
public class AccountCardPage extends BasePage {

    public AccountCardPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public BasePage isPageOpened() {
        return null;
    }

    @Override
    public AccountCardPage isPageOpened(String nameAccount) {
        try {
            wait.until(ExpectedConditions.visibilityOf(driver.findElement
                    (By.xpath(String.format("//*[contains(@class, 'module-title') and contains(text(),'%s')]",
                    nameAccount)))));
        } catch (TimeoutException e) {
            log.error(e.getMessage());
            Assert.fail("Page isn't opened");
        }
        return this;
    }
}
