package com.davidjara.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class CartPage {
    private final Page page;
    private final Locator inventoryItemName;

    public CartPage(Page page) {
        this.page = page;
        this.inventoryItemName = page.getByTestId("inventory-item-name");
    }

    public Locator getItemNames() {
        return inventoryItemName;
    }
}
