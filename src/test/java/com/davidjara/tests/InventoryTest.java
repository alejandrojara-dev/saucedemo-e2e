package com.davidjara.tests;

import com.davidjara.pages.InventoryPage;
import com.davidjara.pages.LoginPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class InventoryTest extends BaseTest {
    private LoginPage loginPage;
    private InventoryPage inventoryPage;

    @BeforeEach
    public void setUpPages() {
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
}
