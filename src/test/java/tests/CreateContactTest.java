package tests;

import dto.Contact;
import dto.User;
import io.qameta.allure.*;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import static org.testng.AssertJUnit.assertTrue;

public class CreateContactTest extends BaseTest {


    @Test
    @Description("Проверка создания нового контакта")
    @Epic("SuiteCRM")
    @Feature("Create contact")
    @Story("Contacts")
    @Severity(SeverityLevel.CRITICAL)
    @Link("Confluence")
    @TmsLink("Jira")
    @Issue("Jira")
    @Owner("Egorov.OI")
    public void checkCreateNewContact() throws InterruptedException {
        String expectedName = Contact.pasha().firstName() + " " + Contact.pasha().lastName();
        loginPage.open()
                .isPageOpened()
                .login(User.will())
                .isPageOpened();
        createContactPage.open()
                .isPageOpened()
                .createContact(Contact.pasha())
                .clickSave();
        assertTrue(expectedName.equalsIgnoreCase(driver.findElement(By.className("module-title-text")).getText()));
    }
}
