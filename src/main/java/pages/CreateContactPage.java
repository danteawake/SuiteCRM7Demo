package pages;

import dto.Contact;
import dto.ContactLombok;
import io.qameta.allure.Step;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import wrappers.CreateContactMainInputs;

@Log4j2
public class CreateContactPage extends BasePage {

    private final By SAVE_BUTTON = By.id("SAVE");
    private final String PAGE_URL = "/index.php?module=Contacts&action=EditView" +
            "&return_module=Contacts&return_action=DetailView";

    public CreateContactPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public CreateContactPage isPageOpened() {
        log.info("Page '{}' opening check", MAIN_URL + PAGE_URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(SAVE_BUTTON));
        return this;
    }

    @Override
    public CreateContactPage open() {
        log.info("Page '{}' opening", MAIN_URL + PAGE_URL);
        driver.get(MAIN_URL + PAGE_URL);
        return this;
    }

    @Step("Заполнение полей создания контакта")
    public CreateContactPage createContact(Contact contact) throws InterruptedException {
        log.info("Filling out the fields with contact '{}'", contact.firstName());
        new CreateContactMainInputs(driver, "First Name").write(contact.firstName());
        new CreateContactMainInputs(driver, "Last Name").write(contact.lastName());
        new CreateContactMainInputs(driver, "Office Phone").write(contact.officePhone());
        new CreateContactMainInputs(driver, "Mobile").write(contact.mobile());
        new CreateContactMainInputs(driver, "Job Title").write(contact.jobTitle());
        new CreateContactMainInputs(driver, "Department").write(contact.department());
        return new CreateContactPage(driver);
    }

    @Step("Заполнение полей создания контакта Lombok")
    public CreateContactPage createContact(ContactLombok contactLombok) throws InterruptedException {
        log.info("Filling out the fields with contact '{}'", contactLombok.getFirstName());
        new CreateContactMainInputs(driver, "First Name").write(contactLombok.getFirstName());
        new CreateContactMainInputs(driver, "Last Name").write(contactLombok.getLastName());
        new CreateContactMainInputs(driver, "Office Phone").write(contactLombok.getOfficePhone());
        new CreateContactMainInputs(driver, "Mobile").write(contactLombok.getMobile());
        new CreateContactMainInputs(driver, "Job Title").write(contactLombok.getJobTitle());
        new CreateContactMainInputs(driver, "Department").write(contactLombok.getDepartment());
        return new CreateContactPage(driver);
    }

    @Step("Клик на кнопку SAVE")
    public void clickSave() {
        log.info("SAVE button click");
        WebElement saveButton = wait.until(ExpectedConditions.elementToBeClickable(SAVE_BUTTON));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", saveButton);
    }
}
