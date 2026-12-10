package org.qademo.tests;

import org.qademo.base.BaseTest;
import org.qademo.pages.HomePage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Timeout(20)
class PlaywrightSmokeTest extends BaseTest {
    @Test
    void shouldOpenPlaywrightHomePage() {
        HomePage homePage = new HomePage(page);

        homePage.navigate("classpath:pages/playwright-home.html");

        assertTrue(homePage.title().contains("Playwright"));
    }
}
