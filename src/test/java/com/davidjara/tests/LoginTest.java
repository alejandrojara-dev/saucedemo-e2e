package com.davidjara.tests;

import com.davidjara.pages.LoginPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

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

    @ParameterizedTest(name = "[{index}] password=\"{0}\"")
    @CsvSource({
            "'', Epic sadface: Password is required",
            "Secret_sauce, Epic sadface: Username and password do not match any user in this service",
            "'secret_sauce ',Epic sadface: Username and password do not match any user in this service",
            "secret_sauc, Epic sadface: Username and password do not match any user in this service",
            "'      ', Epic sadface: Username and password do not match any user in this service"
    })
    void shouldShowErrorForInvalidPassword(String password, String expectedError){
        loginPage.navigate();
        loginPage.login("standard_user", password);
        assertThat(loginPage.getErrorMessage()).hasText(expectedError);
    }

    @Test
    void shouldShowErrorForLockedOutUser(){
        loginPage.navigate();
        loginPage.login("locked_out_user", "secret_sauce");
        assertThat(loginPage.getErrorMessage()).hasText("Epic sadface: Sorry, this user has been locked out.");
    }
}
