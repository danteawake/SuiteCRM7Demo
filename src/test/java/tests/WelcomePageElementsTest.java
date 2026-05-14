package tests;

import dto.User;
import io.qameta.allure.*;
import org.testng.annotations.Test;

import static org.testng.AssertJUnit.assertEquals;

public class WelcomePageElementsTest extends BaseTest {

    @Test
    @Description("Проверка элементов на странице Welcome")
    @Epic("SuiteCRM")
    @Feature("WelcomePage")
    @Story("WelcomePage")
    @Severity(SeverityLevel.CRITICAL)
    @Link("Confluence")
    @TmsLink("Jira")
    @Issue("Jira")
    @Owner("Egorov.OI")
    public void checkUIElements() {
        String expectedWelcomeText = "Welcome to the SuiteCRM 7 Demo";
        String expectedSuiteAssuredH3Text = "Enhanced security, Warranty and Support";

        loginPage.open()
                .isPageOpened()
                .login(User.will())
                .isPageOpened();
        assertEquals(expectedWelcomeText, welcomePage.getWelcomeTitleText());
        assertEquals(expectedSuiteAssuredH3Text, welcomePage.getWelcomeSuiteAssuredH3Text());
    }
}
