package com.davidjara.tests;

import com.davidjara.pages.CartPage;
import com.davidjara.pages.InventoryPage;
import com.davidjara.pages.LoginPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CartTest extends BaseTest{
    private InventoryPage inventoryPage;
    private CartPage cartPage;

    @BeforeEach
    public void setUpPages() {
        LoginPage loginPage = new LoginPage(page);
        loginPage.navigate();
        loginPage.login("standard_user", "secret_sauce");
        inventoryPage = new InventoryPage(page);
        cartPage = new CartPage(page);
    }

    @Test
    void shouldShowAddedProductInCart(){
        inventoryPage.addToCart("Sauce Labs Backpack");
        inventoryPage.goToCart();
        assertThat(cartPage.getItemNames()).hasText("Sauce Labs Backpack");
    }

    @Test
    void shouldShowAllAddedProductsInCart(){
        inventoryPage.addToCart("Sauce Labs Backpack");
        inventoryPage.addToCart("Sauce Labs Bike Light");
        inventoryPage.goToCart();
        assertThat(cartPage.getItemNames()).hasText(new String[]{"Sauce Labs Backpack", "Sauce Labs Bike Light"});
    }

    @Test
    @Disabled("Known bug: checkout button is shown for an empty cart, allowing an empty order")
    void shouldNotAllowCheckoutWithEmptyCart(){
        inventoryPage.goToCart();
        assertThat(cartPage.getCheckoutButton()).isHidden();
    }
}
