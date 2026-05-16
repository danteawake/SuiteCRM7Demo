package tests;

import dto.Account;
import dto.AccountLombok;
import dto.User;
import io.qameta.allure.*;
import org.testng.annotations.Test;

import static org.testng.AssertJUnit.assertTrue;

public class NewAccountTest extends BaseTest {

    @Test
    @Description("Проверка создания нового клиента")
    @Epic("SuiteCRM")
    @Feature("Create account")
    @Story("Account")
    @Severity(SeverityLevel.CRITICAL)
    @Link("Confluence")
    @TmsLink("Jira")
    @Issue("Jira")
    @Owner("Egorov.OI")
    public void checkAddNewAccount() throws InterruptedException {
        loginStep.auth(User.will());
        createAccountStep.createAccountRecord(Account.oleg());
        assertTrue(Account.oleg().name().equalsIgnoreCase(accountPage.getAccountTitleName()));
    }

    @Test
    @Description("Проверка создания нового клиента c использованием Lombok")
    @Owner("Egorov.OI")
    public void checkAddNewAccountLombok() throws InterruptedException {
        loginStep.auth(User.will());
        createAccountStep.createAccountLombok(AccountLombok.oleg());
        assertTrue(AccountLombok.oleg().getName().equalsIgnoreCase(accountPage.getAccountTitleName()));
    }

    @Test
    @Description("Проверка создания нового клиента c использованием Lombok," +
            " создавая клиента внутри теста")
    @Owner("Egorov.OI")
    public void checkAddNewAccountLombok2() throws InterruptedException {
        AccountLombok oleg2 = new AccountLombok(
                "Olegush56721233",
                "937060",
                "93706016",
                "www.avito.ru",
                "Samara, Novo-Sadovaya",
                "Samara, Novo-Vokzalnaya",
                "Novo-Sadovaya",
                "Novo-Vokzalnaya",
                "4448",
                "4545",
                "Analyst"
        );
        loginStep.auth(User.will());
        createAccountStep.createAccountLombok(oleg2);
        assertTrue(oleg2.getName().equalsIgnoreCase(accountPage.getAccountTitleName()));
    }

    @Test
    @Description("Проверка создания нового клиента c использованием Record + AccountFactory")
    @Owner("Egorov.OI")
    public void checkAddNewAccountRecordFactory() throws InterruptedException {
        Account testAccount = Account.olegRecordWithFactory();
        loginStep.auth(User.will());
        createAccountStep.createAccountRecord(testAccount);
        assertTrue(testAccount.name().equalsIgnoreCase(accountPage.getAccountTitleName()));
    }

    @Test
    @Description("Проверка создания нового клиента c использованием Lombok + AccountFactory")
    @Owner("Egorov.OI")
    public void checkAddNewAccountLombokFactory() throws InterruptedException {
        AccountLombok testAccount = AccountLombok.olegLombokWithFactory();
        loginStep.auth(User.will());
        createAccountStep.createAccountLombok(testAccount);
        assertTrue(testAccount.getName().equalsIgnoreCase(accountPage.getAccountTitleName()));
    }
}
