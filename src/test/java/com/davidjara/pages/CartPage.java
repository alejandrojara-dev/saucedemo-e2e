package com.davidjara.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class CartPage {
    private final Page page;
    private final Locator inventoryItemName;
    private final Locator checkoutButton;

    public CartPage(Page page) {
        this.page = page;
        this.inventoryItemName = page.getByTestId("inventory-item-name");
        this.checkoutButton = page.getByTestId("checkout");
    }

    public Locator getItemNames() {
        return inventoryItemName;
    }

    public void checkout(){
        checkoutButton.click();
    }
}
