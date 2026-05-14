package wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CreateContactMainInputs {

    WebDriver driver;
    String label;

    public CreateContactMainInputs(WebDriver driver, String label) {
        this.driver = driver;
        this.label = label;
    }

    public void write(String text) {
        driver.findElement
                (By.xpath(String.format("//div[contains(text(), '%s')]/parent::div//div[2]//input[@type='text']",label)))
                .sendKeys(text);
    }
}
