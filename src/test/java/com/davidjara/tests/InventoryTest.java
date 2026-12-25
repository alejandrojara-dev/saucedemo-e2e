package com.davidjara.tests;

import com.davidjara.pages.InventoryPage;
import com.davidjara.pages.LoginPage;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class InventoryTest {
    private Playwright playwright;
    private Browser browser;
    private Page page;
    private LoginPage loginPage;
    private InventoryPage inventoryPage;

    @BeforeEach
    public void setUp() {
        playwright = Playwright.create();
        playwright.selectors().setTestIdAttribute("data-test");
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        page = browser.newPage();
        loginPage = new LoginPage(page);
        loginPage.navigate();
        loginPage.login("standard_user", "secret_sauce");
        inventoryPage = new InventoryPage(page);
    }

    @Test
    void shouldShowProductsTitle(){
       assertThat(inventoryPage.getTitleText()).hasText("Products");
    }

    @Test
    void shouldAddProductToCart(){
        inventoryPage.addToCart("Sauce Labs Backpack");
        assertThat(inventoryPage.getCartBadge()).hasText("1");
    }



    @AfterEach
    public void tearDown(){
        browser.close();
        playwright.close();
    }
}
