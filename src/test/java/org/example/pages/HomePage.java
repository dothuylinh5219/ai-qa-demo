package org.example.pages;

import com.microsoft.playwright.Page;
import org.example.utils.ConfigReader;

public class HomePage {
    private final Page page;

    public HomePage(Page page) {
        this.page = page;
    }

    public void navigate() {
        page.navigate(ConfigReader.getUrl("baseUrl"));
    }

    public void navigate(String url) {
        page.navigate(ConfigReader.resolveUrl(url));
    }

    public String title() {
        return page.title();
    }
}
