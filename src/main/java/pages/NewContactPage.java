package pages;

import dto.Contact;
import io.qameta.allure.Step;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import wrappers.*;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

@Log4j2
public class NewContactPage extends BasePage {

    public NewContactPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открытие страницы \"Создание нового контакта\"")
    public NewContactPage openPage() {
        driver.get("https://demo.suiteondemand.com/index.php?module=Contacts&action=EditView&return_module=Contacts&return_action=DetailView");
        return this;
    }

    @Override
    public NewContactPage isPageOpened() {
        assertTrue(driver.findElement(By.xpath("//title[contains(text(),'CREATE') and contains(text(), 'Contacts')]"))
                .isEnabled());
        return this;
    }

    @Override
    public BasePage isPageOpened(String title) {
        return null;
    }

    @Step("Заполнение формы \"Новый контакт\"")
    public NewContactPage addNewContact(Contact contact) {
        log.info("Adding new contact with LastName '{}'", contact.getLastName());
        new Input(driver, "First Name").write(contact.getFirstName());
        new Input(driver, "Last Name").write(contact.getLastName());
        new Input(driver, "Office Phone").write(contact.getOfficePhone());
        new Input(driver, "Fax").write(contact.getFax());
        new Input(driver, "Job Title").write(contact.getJobTitle());
        new AddressTextarea(driver, "Primary Address", "Address").write(contact.getAddress());
        new AddressInput(driver, "Primary Address", "City").write(contact.getCity());
        new AddressInput(driver, "Primary Address", "Region").write(contact.getRegion());
        new AddressInput(driver, "Primary Address", "Postal Code").write(contact.getPostalCode());
        new AddressInput(driver, "Primary Address", "Country").write(contact.getCountry());
        new Textarea(driver, "Description").write(contact.getDescription());
        new Dropdown(driver, "Lead Source").select(contact.getLeadSource());
        return this;
    }

    @Step("Заполнение чекбоксов")
    public NewContactPage selectCheckbox() {
        log.info("Choose checkbox for new contact");
        new Checkbox(driver, "OptOut").clickCheckbox();
        new Checkbox(driver, "alt").clickCheckbox();
        return this;
    }

    public NewContactPage verifySelectedCheckbox(String nameCheckbox) {
        assertTrue(driver.findElement(By.xpath(String.format("//input[@type='checkbox' and contains(@name, '%s')]", nameCheckbox)))
                .isSelected());
        return this;
    }

    public NewContactPage verifyUnselectedCheckbox(String nameCheckbox) {
        assertFalse(driver.findElement(By.xpath(String.format("//input[@type='checkbox' and contains(@name, '%s')]", nameCheckbox)))
                .isSelected());
        return this;
    }

    @Step("Нажатие \"Сохранить\"")
    public void clickSave() {
        log.info("Save new contact");
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();",  driver.findElement(By.id("SAVE")));
    }
}
