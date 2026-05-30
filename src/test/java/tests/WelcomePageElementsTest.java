package tests;

import dto.User;
import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import org.testng.annotations.Test;

import static org.testng.AssertJUnit.assertEquals;

public class WelcomePageElementsTest extends BaseTest {

    @Test
    @Description("Проверка элементов на странице Welcome")
    @Owner("Egorov.OI")
    public void checkUIElements() {
        String expectedWelcomeText = "Welcome to the SuiteCRM 7 Demo";
        String expectedSuiteAssuredH3Text = "Enhanced security, Warranty and Support";
        loginStep.auth(User.will());
        assertEquals(expectedWelcomeText, welcomePage.getWelcomeTitleText());
        assertEquals(expectedSuiteAssuredH3Text, welcomePage.getWelcomeSuiteAssuredH3Text());
    }
}
