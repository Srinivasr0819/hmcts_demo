package com.hmcts.scripts;

import com.hmcts.base.BaseTest;
import com.hmcts.pages.LoginPage;
import com.hmcts.utils.ConfigReader;
import org.junit.jupiter.api.Test;

public class LoginPositiveTest extends BaseTest {

    @Test
    void validLoginTest() {
        driver.get(ConfigReader.get("base.url"));

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(
                ConfigReader.get("username"),
                ConfigReader.get("password")
        );
       

        
    }


}
