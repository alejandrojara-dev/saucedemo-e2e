package com.davidjara.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.math.BigDecimal;

public class CheckoutOverviewPage {
    private final Page page;
    private final Locator finishButton;
    private final Locator itemTotalText;
    private final Locator taxText;
    private final Locator totalText;

    public CheckoutOverviewPage(Page page) {
        this.page = page;
        this.finishButton = page.getByTestId("finish");
        this.itemTotalText = page.getByTestId("subtotal-label");
        this.taxText = page.getByTestId("tax-label");
        this.totalText = page.getByTestId("total-label");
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
        return parseAmount(itemTotalText);
    }

    public BigDecimal getTax(){
        return parseAmount(taxText);
    }

    public BigDecimal getTotal(){
        return parseAmount(totalText);
    }
}
