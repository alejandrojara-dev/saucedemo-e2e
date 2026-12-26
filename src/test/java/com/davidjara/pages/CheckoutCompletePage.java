package com.davidjara.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class CheckoutCompletePage {
    private final Page page;
    private final Locator completeHeader;

    public CheckoutCompletePage(Page page) {
        this.page = page;
        this.completeHeader = page.getByTestId("complete-header");
    }

    public Locator getCompleteHeader() {
        return completeHeader;
    }
}
