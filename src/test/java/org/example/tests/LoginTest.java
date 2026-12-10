package org.example.tests;

import org.example.base.BaseTest;
import org.example.pages.LoginPage;
import org.example.utils.LoginUser;
import org.example.utils.UserDataReader;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.api.Timeout;

import java.nio.file.Paths;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Timeout(150)
class LoginTest extends BaseTest {
    static Stream<LoginUser> validUsers() {
        return UserDataReader.getValidUsers().stream();
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("validUsers")
    void shouldLoginWithValidCredentials(LoginUser user) {
        LoginPage loginPage = new LoginPage(page);

        loginPage.navigate();
        loginPage.login(user.getUsername(), user.getPassword());

        boolean dashboardDisplayed = loginPage.waitForDashboard();

        assertTrue(dashboardDisplayed,
                "Login did not reach the dashboard for " + user.getCaseName() + ". "
                        + "Current URL: " + page.url()
                        + ", error: " + loginPage.getErrorMessage());
    }
}
