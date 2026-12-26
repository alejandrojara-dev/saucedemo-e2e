package com.davidjara.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class InventoryPage {
    private final Page page;
    private final Locator titleText;
    private final Locator cartBadge;
    private final Locator cartButton;

    public InventoryPage(Page page) {
        this.page = page;
        this.titleText = page.getByTestId("title");
        this.cartBadge = page.getByTestId("shopping-cart-badge");
        this.cartButton = page.getByTestId("shopping-cart-link");
    }

    public void addToCart(String productName){
        String productDataTest = productName.toLowerCase().replace(" ", "-");
        String testId = "add-to-cart-" + productDataTest;

        Locator addProductButton = page.getByTestId(testId);
        addProductButton.click();
    }

    public void goToCart(){
        cartButton.click();
    }

    public Locator getTitleText() {
        return titleText;
    }

    public Locator getCartBadge() {
        return cartBadge;
    }
}
