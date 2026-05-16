package pages;

import dto.User;
import io.qameta.allure.Step;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

@Log4j2
public class LoginPage extends BasePage {

    private final By LOGIN_FIELD = By.id("user_name");
    private final By PASSWORD_FIELD = By.id("username_password");
    private final By LOGIN_BUTTON = By.name("Login");
    private final String PAGE_URL = "index.php?module=Users&action=Login";

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public LoginPage isPageOpened() {
        log.info("Page '{}' opening check", MAIN_URL + PAGE_URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(LOGIN_BUTTON));
        return this;
    }

    @Override
    public LoginPage open() {
        log.info("Page '{}' opening", MAIN_URL + PAGE_URL);
        driver.get(MAIN_URL + PAGE_URL);
        return this;
    }

    @Step("Авторизация")
    public WelcomePage login(User user) {
//        log.info("Autorisation with user '{}'", user.login()); - дубль в логах
        driver.findElement(LOGIN_FIELD).sendKeys(user.login());
        driver.findElement(PASSWORD_FIELD).sendKeys(user.password());
        driver.findElement(LOGIN_BUTTON).click();
        return new WelcomePage(driver);
    }
}
