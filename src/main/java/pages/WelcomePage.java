package pages;

import io.qameta.allure.Step;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

@Log4j2
public class WelcomePage extends BasePage {

    private final By WELCOME_TITLE = By.xpath("//div[@id='about_header']/h1");
    private final By ABOUT_SITE_ELEMENT = By.cssSelector("div.about_suite:nth-of-type(2) > h3");
    private final String PAGE_URL = "index.php?module=Home&action=Demo";

    public WelcomePage(WebDriver driver) {
        super(driver);
    }

    @Override
    public WelcomePage isPageOpened() {
        log.info("Page '{}' opening check", MAIN_URL + PAGE_URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(WELCOME_TITLE));
        return this;
    }

    @Override
    public WelcomePage open() {
        log.info("Page '{}' opening", MAIN_URL + PAGE_URL);
        driver.get(MAIN_URL + PAGE_URL);
        return this;
    }

    @Step("Получение текста приветственного заголовка")
    public String getWelcomeTitleText() {
        String webElementText = driver.findElement(WELCOME_TITLE).getText();
        log.info("Get '{}' webelement text", webElementText);
        return webElementText;
    }

    @Step("Получение текста SuiteAssured H3")
    public String getWelcomeSuiteAssuredH3Text() {
        String webElementText = driver.findElement(ABOUT_SITE_ELEMENT).getText();
        log.info("Get '{}' webelement text", webElementText);
        return webElementText;
    }
}
