package tests;

import dto.Contact;
import dto.ContactLombok;
import dto.User;
import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import static org.testng.AssertJUnit.assertTrue;

@Log4j2
public class CreateContactTest extends BaseTest {

    @Test
    @Description("Проверка создания нового контакта")
    @Owner("Egorov.OI")
    public void checkCreateNewContact() throws InterruptedException {
        String expectedName = Contact.pasha().firstName() + " " + Contact.pasha().lastName();
        loginStep.auth(User.will());
        createContactStep.createContact(Contact.pasha());
        assertTrue(expectedName.equalsIgnoreCase(driver.findElement(By.className("module-title-text")).getText()));
    }

    @Test
    @Description("Проверка создания нового контакта Lombok")
    @Owner("Egorov.OI")
    public void checkCreateNewContactLombok() throws InterruptedException {
        String expectedName = ContactLombok.pashaLombok().getFirstName() + " " + Contact.pasha().lastName();
        loginStep.auth(User.will());
        createContactStep.createContactLombok(ContactLombok.pashaLombok());
        assertTrue(expectedName.equalsIgnoreCase(driver.findElement(By.className("module-title-text")).getText()));
    }
}
