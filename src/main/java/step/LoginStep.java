package step;

import dto.User;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import pages.WelcomePage;

@Log4j2
public class LoginStep {

    WebDriver driver;
    LoginPage loginPage;

    public LoginStep(WebDriver driver) {
        this.driver = driver;
        loginPage = new LoginPage(driver);
    }

    public WelcomePage auth(User user) {
        log.info("Authorisation with user '{}'", user.login());
        loginPage.open()
                .isPageOpened()
                .login(user)
                .isPageOpened();
        return new WelcomePage(driver);
    }
}
