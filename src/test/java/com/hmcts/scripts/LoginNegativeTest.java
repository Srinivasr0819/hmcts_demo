package com.hmcts.scripts;

import com.hmcts.base.BaseTest;
import com.hmcts.pages.LoginPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class LoginNegativeTest extends BaseTest {

    @Test
    void invalidLoginTest() {
        driver.get("https://the-internet.herokuapp.com/login");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("wronguser", "wrongpassword");

        Assertions.assertTrue(
                loginPage.getMessage().contains("Your username is invalid"),
                "Expected invalid login message"
        );
    }
}
