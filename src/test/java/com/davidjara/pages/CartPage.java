package com.davidjara.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class CartPage {
    private final Page page;
    private final Locator itemNames;
    private final Locator checkoutButton;

    public CartPage(Page page) {
        this.page = page;
        this.itemNames = page.getByTestId("inventory-item-name");
        this.checkoutButton = page.getByTestId("checkout");
    }

    public Locator getItemNames() {
        return itemNames;
    }

    public void checkout(){
        checkoutButton.click();
    }

    public Locator getCheckoutButton() {
        return checkoutButton;
    }
}
