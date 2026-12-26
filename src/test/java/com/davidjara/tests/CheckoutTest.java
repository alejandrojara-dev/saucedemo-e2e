package com.davidjara.tests;

import com.davidjara.pages.CartPage;
import com.davidjara.pages.CheckoutCompletePage;
import com.davidjara.pages.CheckoutInfoPage;
import com.davidjara.pages.InventoryPage;
import com.davidjara.pages.CheckoutOverviewPage;
import com.davidjara.pages.LoginPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CheckoutTest extends BaseTest{
    private InventoryPage inventoryPage;
    private CartPage cartPage;
    private CheckoutOverviewPage checkoutOverviewPage;
    private CheckoutInfoPage checkoutInfoPage;
    private CheckoutCompletePage checkoutCompletePage;

    @BeforeEach
    public void setUpPages() {
        LoginPage loginPage = new LoginPage(page);
        loginPage.navigate();
        loginPage.login("standard_user", "secret_sauce");
        inventoryPage = new InventoryPage(page);
        cartPage = new CartPage(page);
        checkoutOverviewPage = new CheckoutOverviewPage(page);
        checkoutInfoPage = new CheckoutInfoPage(page);
        checkoutCompletePage = new CheckoutCompletePage(page);
    }

    @Test
    void shouldCompletePurchase(){
        inventoryPage.addToCart("Sauce Labs Backpack");
        inventoryPage.goToCart();
        cartPage.checkout();
        checkoutInfoPage.fillInfo("David", "Jara", "EC1234");
        checkoutInfoPage.continueToOverview();
        checkoutOverviewPage.finish();
        assertThat(checkoutCompletePage.getCompleteHeader()).hasText("Thank you for your order!");
    }

}
