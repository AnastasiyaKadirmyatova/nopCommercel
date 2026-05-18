package tests;

import dto.Account;
import dto.AccountFactory;
import io.qameta.allure.*;
import org.testng.annotations.Test;

@Epic("E2E")
@Feature("Работа с аккаунтами")
@Owner("Anastasiya Kadirmyatova")
public class NewAccountTest extends BaseTest {

    Account account = new Account("Anastasiya", "55-23-56", "+793005274", "Pushkina", "Moscow",
            "Moscowskaya obl", "000000", "Russia", "", "Partner", "Energy");

    Account account1 = Account.builder()
            .name("Anastasiya")
            .officePhone("55-23-56")
            .fax("793005274")
            .street("Pushkina")
            .city("Moscow")
            .region("Moscow obl")
            .postalCode("000000")
            .country("Russiya")
            .type("Partner")
            .industry("Energy")
            .build();

    Account account2 = AccountFactory.getAccount("Partner", "Energy");

    @Test
    @Description("Проверка создания нового аккаунта")
    @Story("Создание аккаунта")
    @Severity(SeverityLevel.CRITICAL)
    @TmsLink("CSEODO-1")
    public void checkAddNewAccount() {
        loginPage
                .open()
                .isPageOpened()
                .login("will", "will");
        newAccountPage
                .openPage()
                .isPageOpened()
                .verifyUnselectedCheckbox("OptOut")
                .verifyUnselectedCheckbox("shipping")
                .selectCheckbox()
                .addNewAccount(account2)
                .clickSave();
        accountCardPage.isPageOpened(account2.getName());
    }
}
