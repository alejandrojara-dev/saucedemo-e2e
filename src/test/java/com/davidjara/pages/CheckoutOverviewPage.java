package com.davidjara.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class CheckoutOverviewPage {
    private final Page page;
    private final Locator finishButton;

    public CheckoutOverviewPage(Page page) {
        this.page = page;
        this.finishButton = page.getByTestId("finish");
    }

    public void finish(){
        finishButton.click();
    }
}
