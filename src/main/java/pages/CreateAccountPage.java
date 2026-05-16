package pages;

import dto.Account;
import dto.AccountLombok;
import io.qameta.allure.Step;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import wrappers.AddressInput;
import wrappers.AddressTextAres;
import wrappers.Dropdown;
import wrappers.Input;

@Log4j2
public class CreateAccountPage extends BasePage {

    private final By SAVE_BUTTON = By.id("SAVE");
    private final String PAGE_URL = "index.php?module=Accounts&action=EditView" +
            "&return_module=Accounts&return_action=DetailView";

    public CreateAccountPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public CreateAccountPage isPageOpened() {
        log.info("Page '{}' opening check", MAIN_URL + PAGE_URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(SAVE_BUTTON));
        return this;
    }

    @Override
    public CreateAccountPage open() {
        log.info("Page '{}' opening", MAIN_URL + PAGE_URL);
        driver.get(MAIN_URL + PAGE_URL);
        return this;
    }

    @Step("Заполнение полей создания нового аккаунта")
    public CreateAccountPage addNewAccount(Account account) {
        log.info("Logging with account '{}'", account.name());
        new Input(driver, "Name").write(account.name());
        new Input(driver, "Office Phone").write(account.phone());
        new Input(driver, "Fax").write(account.fax());
        new Input(driver, "Website").write(account.website());
        new AddressTextAres(driver, "Billing Address", "Street").write(account.billingAddressStreet());
        new AddressTextAres(driver, "Shipping Address", "Street").write(account.billingAddressStreet());
        new Dropdown(driver, "Type").select(account.dropdownChoice());
        new AddressInput(driver, "Billing Address", "City").write(account.billingAddressCity());
        new AddressInput(driver, "Billing Address", "State/Region").write(account.billingAddressState());
        new AddressInput(driver, "Shipping Address", "City").write(account.shippingAddressCity());
        new AddressInput(driver, "Shipping Address", "State/Region").write(account.shippingAddressState());
        return new CreateAccountPage(driver);
    }

    @Step("Заполнение полей создания нового аккаунта (Lombok)")
    public CreateAccountPage addNewAccountLombok(AccountLombok accountLombok) {
        log.info("Filling out the fields with account '{}'", accountLombok.getName());
        new Input(driver, "Name").write(accountLombok.getName());
        new Input(driver, "Office Phone").write(accountLombok.getPhone());
        new Input(driver, "Fax").write(accountLombok.getFax());
        new Input(driver, "Website").write(accountLombok.getWebsite());
        new AddressTextAres(driver, "Billing Address", "Street").write(accountLombok.getBillingAddressStreet());
        new AddressTextAres(driver, "Shipping Address", "Street").write(accountLombok.getShippingAddressStreet());
        new Dropdown(driver, "Type").select(accountLombok.getDropdownChoice());
        new AddressInput(driver, "Billing Address", "City").write(accountLombok.getBillingAddressCity());
        new AddressInput(driver, "Billing Address", "State/Region").write(accountLombok.getBillingAddressState());
        new AddressInput(driver, "Shipping Address", "City").write(accountLombok.getShippingAddressCity());
        new AddressInput(driver, "Shipping Address", "State/Region").write(accountLombok.getShippingAddressState());
        return new CreateAccountPage(driver);
    }

    @Step("Клик на кнопку SAVE")
    public AccountPage clickSave() {
        log.info("SAVE button click");
        WebElement saveButton = wait.until(ExpectedConditions.elementToBeClickable(SAVE_BUTTON));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", saveButton);
        return new AccountPage(driver);
    }
}
