package step;

import dto.Contact;
import dto.ContactLombok;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.WebDriver;
import pages.CreateContactPage;

@Log4j2
public class CreateContactStep {
    WebDriver driver;
    CreateContactPage createContactPage;

    public CreateContactStep(WebDriver driver) {
        this.driver = driver;
        createContactPage = new CreateContactPage(driver);
    }

    public void createContact(Contact contact) throws InterruptedException {
        log.info("Create contact '{}'", contact.firstName());
        createContactPage.open()
                .isPageOpened()
                .createContact(contact)
                .clickSave();
    }

    public void createContactLombok(ContactLombok contactLombok) throws InterruptedException {
        log.info("Create contact '{}'", contactLombok.getFirstName());
        createContactPage.open()
                .isPageOpened()
                .createContact(contactLombok)
                .clickSave();
    }
}
