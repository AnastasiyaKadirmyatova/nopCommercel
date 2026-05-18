package tests;

import dto.Contact;
import dto.ContactFactory;
import io.qameta.allure.*;
import org.testng.annotations.Test;

@Epic("E2E")
@Feature("Работа с контактами")
@Owner("Anastasiya Kadirmyatova")
public class NewContactTest extends BaseTest {

    Contact contact = new Contact("Name1", "LastName1", "55-23-56", "+7911111111",
            "ingener", "Financy", "Anastasiya", "+79999999", "Pushkina",
            "Moscow", "Moscow obl", "0000000", "Russia", "", "Partner");

    Contact contact1 = ContactFactory.getContact("Partner");

    @Test
    @Description("Проверка создания нового контакта")
    @Story("Создание контакта")
    @Severity(SeverityLevel.CRITICAL)
    @TmsLink("CSEODO-2")
    public void checkAddNewContact() {
        loginPage
                .open()
                .isPageOpened()
                .login("will", "will");
        newContactPage
                .openPage()
                .isPageOpened()
                .verifyUnselectedCheckbox("OptOut")
                .verifyUnselectedCheckbox("alt")
                .selectCheckbox()
                .addNewContact(contact1)
                .clickSave();
        contactCardPage.isPageOpened(contact1.getLastName());
    }
}
