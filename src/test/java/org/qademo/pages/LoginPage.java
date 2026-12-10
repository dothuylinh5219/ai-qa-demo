package org.qademo.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.TimeoutError;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;
import com.microsoft.playwright.options.WaitUntilState;
import org.qademo.utils.ConfigReader;

import java.util.regex.Pattern;

public class LoginPage {
    private final Page page;
    private final Locator usernameInput;
    private final Locator passwordInput;
    private final Locator loginButton;
    private final Locator errorMessage;

    public LoginPage(Page page) {
        this.page = page;
        this.usernameInput = page.getByLabel("Email address *");
        this.passwordInput = page.getByLabel("Password *");
        this.loginButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login"));
        this.errorMessage = page.locator("[data-test='error']");
    }

    public void navigate() {
        page.navigate(
                ConfigReader.getUrl("baseUrl") + "auth/login",
                new Page.NavigateOptions()
                        .setTimeout(ConfigReader.getInt("navigationTimeout", 50000))
                        .setWaitUntil(WaitUntilState.DOMCONTENTLOADED)
        );
        usernameInput.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(ConfigReader.getInt("timeout", 50000)));
    }

    public void login(String username, String password) {
        usernameInput.fill(username);
        passwordInput.fill(password);
        loginButton.click();
    }

    public boolean waitForDashboard() {
        try {
            page.waitForURL(Pattern.compile(".*/(account|admin/dashboard)(?:/.*)?(?:\\?.*)?$"),
                    new Page.WaitForURLOptions()
                    .setTimeout(ConfigReader.getInt("navigationTimeout", 120000)));
            return true;
        } catch (TimeoutError e) {
            return false;
        }
    }

    public boolean isDashboardDisplayed() {
        return page.url().contains("/account") || page.url().contains("/admin/dashboard");
    }

    public String getErrorMessage() {
        if (!errorMessage.isVisible()) {
            return "<no visible login error>";
        }
        return errorMessage.innerText().trim();
    }
}
