package pages;

import dto.Contact;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import wrappers.CreateContactMainInputs;

public class CreateContactPage extends BasePage {

    private final By SAVE_BUTTON = By.id("SAVE");

    public CreateContactPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public CreateContactPage isPageOpened() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(SAVE_BUTTON));
        return this;
    }

    @Override
    public CreateContactPage open() {
        driver.get(MAIN_URL
                + "/index.php?module=Contacts&action=EditView&return_module=Contacts&return_action=DetailView");
        return this;
    }

    @Step("Заполнение полей создания контакта")
    public CreateContactPage createContact(Contact contact) throws InterruptedException {
        new CreateContactMainInputs(driver, "First Name").write(contact.firstName());
        new CreateContactMainInputs(driver, "Last Name").write(contact.lastName());
        new CreateContactMainInputs(driver, "Office Phone").write(contact.officePhone());
        new CreateContactMainInputs(driver, "Mobile").write(contact.mobile());
        new CreateContactMainInputs(driver, "Job Title").write(contact.jobTitle());
        new CreateContactMainInputs(driver, "Department").write(contact.department());
        return new CreateContactPage(driver);
    }

    @Step("Клик на кнопку SAVE")
    public void clickSave() {
        WebElement saveButton = wait.until(ExpectedConditions.elementToBeClickable(SAVE_BUTTON));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", saveButton);
    }
}
