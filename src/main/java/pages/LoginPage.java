package pages;

import dto.User;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {

    private final By LOGIN_FIELD = By.id("user_name");
    private final By PASSWORD_FIELD = By.id("username_password");
    private final By LOGIN_BUTTON = By.name("Login");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public LoginPage isPageOpened() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(LOGIN_BUTTON));
        return this;
    }

    @Override
    public LoginPage open() {
        driver.get(MAIN_URL + "index.php?module=Users&action=Login");
        return this;
    }

    @Step("Авторизация")
    public WelcomePage login(User user) {
        driver.findElement(LOGIN_FIELD).sendKeys(user.login());
        driver.findElement(PASSWORD_FIELD).sendKeys(user.password());
        driver.findElement(LOGIN_BUTTON).click();
        return new WelcomePage(driver);
    }
}
