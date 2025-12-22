package com.hmcts.scripts;

import com.hmcts.base.BaseTest;
import com.hmcts.pages.LoginPage;
import com.hmcts.utils.ConfigReader;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class LoginPositiveTest extends BaseTest {

    @Test
    void validLoginTest() {
        test = extent.createTest("Positive Login Test");
        driver.get(ConfigReader.get("base.url"));
        test.info("Navigated to login page");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(
                ConfigReader.get("username"),
                ConfigReader.get("password")
        );
       
        String actualTitle = driver.getTitle();
        String expectedTitle = "The Internet";

        Assertions.assertEquals(
                expectedTitle,
                actualTitle,
                "Login should succeed only if page title matches"
        );

        test.pass("Login successful and page title validated");
    }

        
    }



