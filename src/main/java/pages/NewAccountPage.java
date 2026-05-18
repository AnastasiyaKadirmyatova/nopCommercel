package pages;

import dto.Account;
import io.qameta.allure.Step;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import wrappers.*;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

@Log4j2
public class NewAccountPage extends BasePage {

    public NewAccountPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открытие страницы \"Создание нового аккаунта\"")
    public NewAccountPage openPage() {
        driver.get("https://demo.suiteondemand.com/index.php?module=Accounts&action=EditView&return_module=Accounts&return_action=DetailView");
        return this;
    }

    @Override
    public NewAccountPage isPageOpened() {
        assertTrue(driver.findElement(By.xpath("//title[contains(text(),'CREATE') and contains(text(), 'Accounts')]"))
                .isEnabled());
        return this;
    }

    @Override
    public BasePage isPageOpened(String title) {
        return null;
    }

    @Step("Заполнение формы \"Новый аккаунт\"")
    public NewAccountPage addNewAccount(Account account) {
        log.info("Adding new account with name '{}'", account.getName());
        new Input(driver, "Name").write(account.getName());
        new Input(driver, "Office Phone").write(account.getOfficePhone());
        new Input(driver, "Fax").write(account.getFax());
        new AddressTextarea(driver, "Billing Address", "Street").write(account.getStreet());
        new AddressInput(driver, "Billing Address", "City").write(account.getCity());
        new AddressInput(driver, "Billing Address", "Region").write(account.getRegion());
        new AddressInput(driver, "Billing Address", "Postal Code").write(account.getPostalCode());
        new AddressInput(driver, "Billing Address", "Country").write(account.getCountry());
        new Textarea(driver, "Description").write(account.getDescription());
        new Dropdown(driver, "Type").select(account.getType());
        new Dropdown(driver, "Industry").select(account.getIndustry());
        return this;
    }

    @Step("Заполнение чекбоксов")
    public NewAccountPage selectCheckbox() {
        log.info("Choose checkbox for new account");
        new Checkbox(driver, "OptOut").clickCheckbox();
        new Checkbox(driver, "shipping").clickCheckbox();
        return this;
    }

    public NewAccountPage verifySelectedCheckbox(String nameCheckbox) {
        assertTrue(driver.findElement(By.xpath(String.format("//input[@type='checkbox' and contains(@name, '%s')]", nameCheckbox)))
                .isSelected());
        return this;
    }

    public NewAccountPage verifyUnselectedCheckbox(String nameCheckbox) {
        assertFalse(driver.findElement(By.xpath(String.format("//input[@type='checkbox' and contains(@name, '%s')]", nameCheckbox)))
                .isSelected());
        return this;
    }

    @Step("Нажатие \"Сохранить\"")
    public void clickSave() {
        log.info("Save new account");
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();",  driver.findElement(By.id("SAVE")));
    }
}
