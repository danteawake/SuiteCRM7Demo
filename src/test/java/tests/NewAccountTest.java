package tests;

import dto.Account;
import dto.User;
import io.qameta.allure.*;
import org.testng.annotations.Test;

import static org.testng.AssertJUnit.assertTrue;

public class NewAccountTest extends BaseTest {

    @Test
    @Description("Проверка создания нового аккаунта")
    @Epic("SuiteCRM")
    @Feature("Create account")
    @Story("Account")
    @Severity(SeverityLevel.CRITICAL)
    @Link("Confluence")
    @TmsLink("Jira")
    @Issue("Jira")
    @Owner("Egorov.OI")
    public void checkAddNewCustomer() throws InterruptedException {
        loginPage.open()
                .isPageOpened()
                .login(User.will())
                .open()
                .isPageOpened();
        //--CreateAccountPage
        createAccountPage.open()
                .isPageOpened()
                .addNewAccount(Account.oleg())
                .clickSave();
        //--AccountPage
        accountPage.isPageOpened();
        assertTrue(Account.oleg().name().equalsIgnoreCase(accountPage.getAccountTitleName()));
    }
}
