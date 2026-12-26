package com.davidjara.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class CheckoutInfoPage {
    private final Page page;
    private final Locator firstNameInput;
    private final Locator lastNameInput;
    private final Locator postalCodeInput;
    private final Locator continueButton;
    private final Locator errorAlert;

    public CheckoutInfoPage(Page page) {
        this.page = page;
        this.firstNameInput = page.getByTestId("firstName");
        this.lastNameInput = page.getByTestId("lastName");
        this.postalCodeInput = page.getByTestId("postalCode");
        this.continueButton = page.getByTestId("continue");
        this.errorAlert = page.getByTestId("error");
    }

    public void fillInfo(String firstName, String lastName, String postalCode){
        firstNameInput.fill(firstName);
        lastNameInput.fill(lastName);
        postalCodeInput.fill(postalCode);
    }

    public void continueToOverview(){
        continueButton.click();
    }

    public Locator getErrorAlert() {
        return errorAlert;
    }
}
