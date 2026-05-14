package wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Dropdown {
    WebDriver driver;
    String label;

    public Dropdown(WebDriver driver, String label) {
        this.driver = driver;
        this.label = label;
    }

    public void select(String option) {
        String SELECT_PATTERN = "//*[contains(text(),'%s')" +
                " and contains(@class,'label')]" +
                "/following-sibling::div//";
        driver.findElement
                (By.xpath(String.format(SELECT_PATTERN + "select", label))).click();
        driver.findElement
                (By.xpath(String.format(SELECT_PATTERN + "option[contains(text(),'%s')]", label, option))).click();
    }
}
