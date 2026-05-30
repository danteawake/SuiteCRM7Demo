package tests;

import io.qameta.allure.Description;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.AccountPage;
import pages.CreateAccountPage;
import pages.CreateContactPage;
import pages.WelcomePage;
import step.CreateAccountStep;
import step.CreateContactStep;
import step.LoginStep;

import java.time.Duration;
import java.util.HashMap;

public class BaseTest {

    protected WebDriver driver;

    protected CreateAccountPage createAccountPage;
    protected AccountPage accountPage;
    protected WelcomePage welcomePage;
    protected CreateContactPage createContactPage;
    protected LoginStep loginStep;
    protected CreateAccountStep createAccountStep;
    protected CreateContactStep createContactStep;

    @BeforeMethod(alwaysRun = true, description = "Настройка браузера")
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        HashMap<String, Object> chromePrefs = new HashMap<>();
        chromePrefs.put("credentials_enable_service", false);
        chromePrefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", chromePrefs);

        options.addArguments("--incognito",
                "--disable_notifications",
                "--disable-popup-blocking",
                "--disable-infobars");

        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        createAccountPage = new CreateAccountPage(driver);
        accountPage = new AccountPage(driver);
        welcomePage = new WelcomePage(driver);
        createContactPage = new CreateContactPage(driver);
        loginStep = new LoginStep(driver);
        createAccountStep = new CreateAccountStep(driver);
        createContactStep = new CreateContactStep(driver);
    }

    @AfterMethod(alwaysRun = true, description = "Закрытие браузера")
    @Description("Закрытие браузера")
    public void tearDown() {
        driver.quit();
    }
}
