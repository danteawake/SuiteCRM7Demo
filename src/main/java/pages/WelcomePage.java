package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class WelcomePage extends BasePage{

    private final By WELCOME_TITLE = By.xpath("//div[@id='about_header']/h1");
    private final By ABOUT_SITE_ELEMENT = By.cssSelector("div.about_suite:nth-of-type(2) > h3");

    public WelcomePage(WebDriver driver) {
        super(driver);
    }

    @Override
    public WelcomePage isPageOpened() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(WELCOME_TITLE));
        return this;
    }

    @Override
    public WelcomePage open() {
        driver.get(MAIN_URL +
                "index.php?module=Home&action=Demo");
        return this;
    }

    @Step("Получение текста приветственного заголовка")
    public String getWelcomeTitleText(){
        return driver.findElement(WELCOME_TITLE).getText();
    }

    @Step("Получение текста SuiteAssured H3")
    public String getWelcomeSuiteAssuredH3Text(){
        return driver.findElement(ABOUT_SITE_ELEMENT).getText();
    }


}
