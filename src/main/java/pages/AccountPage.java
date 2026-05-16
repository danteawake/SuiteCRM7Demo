package pages;

import io.qameta.allure.Step;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

@Log4j2
public class AccountPage extends BasePage {

    private final By ADD_TO_FAVOURITE_STAR = By.className("favorite_icon_outline");
    private final By ACCOUNT_TITLE_NAME = By.className("module-title-text");
    private final String PAGE_URL = "index.php?action=DetailView&module=Accounts";

    public AccountPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public AccountPage isPageOpened() {
        log.info("Page '{}' opening check", MAIN_URL + PAGE_URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(ADD_TO_FAVOURITE_STAR));
        return this;
    }

    /**
     * Требуется доработка
     */
    @Deprecated
    @Override
    public AccountPage open() {
        log.info("Page '{}' opening", MAIN_URL + PAGE_URL);
        driver.get(MAIN_URL + PAGE_URL);
        return this;
    }

    @Step("Получение имени аккаунта")
    public String getAccountTitleName() {
        String webElementText = driver.findElement(ACCOUNT_TITLE_NAME).getText();
        log.info("Get '{}' webelement text", webElementText);
        return webElementText;
    }
}
