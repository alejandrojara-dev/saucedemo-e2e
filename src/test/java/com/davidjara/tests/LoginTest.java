package com.davidjara.tests;

import com.davidjara.pages.LoginPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginTest extends BaseTest {
    private LoginPage loginPage;

    @BeforeEach
    public void setUpPages() {
        loginPage = new LoginPage(page);
    }

    @Test
    void shouldLoginWithValidCredentials(){
        loginPage.navigate();
        loginPage.login("standard_user", "secret_sauce");
        assertThat(page).hasURL("https://www.saucedemo.com/inventory.html");
    }

    @Test
    void shouldShowErrorForLockedOutUser(){
        loginPage.navigate();
        loginPage.login("locked_out_user", "secret_sauce");
        assertThat(loginPage.getErrorMessage()).hasText("Epic sadface: Sorry, this user has been locked out.");
    }

    @Test
    void shouldShowErrorForInvalidPassword(){
        loginPage.navigate();
        loginPage.login("standard_user", "123456");
        assertThat(loginPage.getErrorMessage()).hasText("Epic sadface: Username and password do not match any user in this service");
    }
}
