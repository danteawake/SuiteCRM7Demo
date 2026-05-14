package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AccountPage extends BasePage {

    private final By ADD_TO_FAVOURITE_STAR = By.className("favorite_icon_outline");
    private final By ACCOUNT_TITLE_NAME = By.className("module-title-text");

    public AccountPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public AccountPage isPageOpened() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(ADD_TO_FAVOURITE_STAR));
        return this;
    }

    /**
     * Требуется доработка
     */
    @Deprecated
    @Override
    public AccountPage open() {
        driver.get(MAIN_URL +
                "index.php?action=DetailView&module=Accounts");
        return this;
    }

    @Step("Получение имени аккаунта")
    public String getAccountTitleName() {
        return driver.findElement(ACCOUNT_TITLE_NAME).getText();
    }
}
