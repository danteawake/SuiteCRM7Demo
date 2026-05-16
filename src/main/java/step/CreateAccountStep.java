package step;

import dto.Account;
import dto.AccountLombok;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.WebDriver;
import pages.AccountPage;
import pages.CreateAccountPage;

@Log4j2
public class CreateAccountStep {
    WebDriver driver;
    CreateAccountPage createAccountPage;

    public CreateAccountStep(WebDriver driver) {
        this.driver = driver;
        createAccountPage = new CreateAccountPage(driver);
    }

    public AccountPage createAccountRecord(Account account) {
        log.info("Create account '{}'", account.name());
        createAccountPage.open()
                .isPageOpened()
                .addNewAccount(account)
                .clickSave()
                .isPageOpened();
        return new AccountPage(driver);
    }

    public AccountPage createAccountLombok(AccountLombok accountLombok) {
        log.info("Create account '{}'", accountLombok.getName());
        createAccountPage.open()
                .isPageOpened()
                .addNewAccountLombok(accountLombok)
                .clickSave()
                .isPageOpened();
        return new AccountPage(driver);
    }
}
