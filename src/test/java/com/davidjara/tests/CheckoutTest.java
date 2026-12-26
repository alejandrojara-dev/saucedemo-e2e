package com.davidjara.tests;

import com.davidjara.pages.CartPage;
import com.davidjara.pages.CheckoutCompletePage;
import com.davidjara.pages.CheckoutInfoPage;
import com.davidjara.pages.InventoryPage;
import com.davidjara.pages.CheckoutOverviewPage;
import com.davidjara.pages.LoginPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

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

    @Test
    void shouldCalculateOrderTotalCorrectly(){
        inventoryPage.addToCart("Sauce Labs Backpack");
        inventoryPage.addToCart("Sauce Labs Bike Light");
        inventoryPage.goToCart();
        cartPage.checkout();
        checkoutInfoPage.fillInfo("David", "Jara", "EC1234");
        checkoutInfoPage.continueToOverview();
        BigDecimal itemTotal = checkoutOverviewPage.getItemTotal();
        BigDecimal tax = checkoutOverviewPage.getTax();
        BigDecimal total = checkoutOverviewPage.getTotal();
        assertEquals(0, itemTotal.compareTo(new BigDecimal("39.98")), "Item total should equal the sum of the product prices");
        BigDecimal expectedTotal = itemTotal.add(tax);
        assertEquals(0, total.compareTo(expectedTotal), "Total should equal item total plus tax");
    }

    @ParameterizedTest
    @CsvSource({
            " '', Jara, EC1234, Error: First Name is required ",
            " David, '', EC1234, Error: Last Name is required",
            "David, Jara, '', Error: Postal Code is required "
    })
    void shouldShowErrorForMissingInfo(String firstName, String lastName, String postalCode, String errorMessage){
        inventoryPage.addToCart("Sauce Labs Backpack");
        inventoryPage.addToCart("Sauce Labs Bike Light");
        inventoryPage.goToCart();
        cartPage.checkout();
        checkoutInfoPage.fillInfo(firstName, lastName, postalCode);
        checkoutInfoPage.continueToOverview();
        assertThat(checkoutInfoPage.getErrorAlert()).hasText(errorMessage);
    }

}
