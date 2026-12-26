package com.davidjara.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.math.BigDecimal;

public class CheckoutOverviewPage {
    private final Page page;
    private final Locator finishButton;
    private final Locator itemTotalLabel;
    private final Locator taxLabel;
    private final Locator totalLabel;

    public CheckoutOverviewPage(Page page) {
        this.page = page;
        this.finishButton = page.getByTestId("finish");
        this.itemTotalLabel = page.getByTestId("subtotal-label");
        this.taxLabel = page.getByTestId("tax-label");
        this.totalLabel = page.getByTestId("total-label");
    }

    public void finish(){
        finishButton.click();
    }

    private BigDecimal parseAmount(Locator label){
        String text = label.textContent();
        String number = text.substring(text.indexOf("$")+1);
        return new BigDecimal(number);
    }

    public BigDecimal getItemTotal(){
        return parseAmount(itemTotalLabel);
    }

    public BigDecimal getTax(){
        return parseAmount(taxLabel);
    }

    public BigDecimal getTotal(){
        return parseAmount(totalLabel);
    }
}
