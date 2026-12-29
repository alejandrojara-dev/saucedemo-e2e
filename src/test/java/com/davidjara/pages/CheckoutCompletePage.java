package com.davidjara.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class CheckoutCompletePage {
    private final Page page;
    private final Locator completeHeader;
    private final Locator backToProducts;

    public CheckoutCompletePage(Page page) {
        this.page = page;
        this.completeHeader = page.getByTestId("complete-header");
        this.backToProducts = page.getByTestId("back-to-products");
    }

    public Locator getCompleteHeader() {
        return completeHeader;
    }

    public void goBackToProducts(){
        backToProducts.click();
    }
}
