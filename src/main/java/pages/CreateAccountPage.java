package pages;

import dto.Account;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import wrappers.AddressInput;
import wrappers.AddressTextAres;
import wrappers.Dropdown;
import wrappers.Input;

public class CreateAccountPage extends BasePage {

    private final By SAVE_BUTTON = By.id("SAVE");

    public CreateAccountPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public CreateAccountPage isPageOpened() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(SAVE_BUTTON));
        return this;
    }

    @Override
    public CreateAccountPage open() {
        driver.get(MAIN_URL +
                "index.php?module=Accounts&action=EditView&return_module=Accounts&return_action=DetailView");
        return this;
    }

    @Step("Заполнение полей создания нового аккаунта")
    public CreateAccountPage addNewAccount(Account account) {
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

    @Step("Клик на кнопку SAVE")
    public void clickSave() {
        WebElement saveButton = wait.until(ExpectedConditions.elementToBeClickable(SAVE_BUTTON));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", saveButton);
    }
}
