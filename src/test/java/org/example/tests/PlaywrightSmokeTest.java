package org.example.tests;

import org.example.base.BaseTest;
import org.example.pages.HomePage;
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
