package tests.loginPage;

import constants.Constant;
import org.testng.annotations.Test;
import tests.base.BaseTest;

public class LoginTest extends BaseTest {

    @Test(description = "[AQAPRACT-534] Sign in with valid email and password")
    public void checkLogin (){
        basePage.open(Constant.Urls.BASE_URL + Constant.Paths.LOGIN);
        loginPage.loginUser("example@abs.com","pass123EU");
    }

    @Test(description = "[AQAPRACT-535] Sign in with valid email and password")
    public void checkInvalidLogin (){
        basePage.open(Constant.Urls.BASE_URL + Constant.Paths.LOGIN);
        loginPage.loginUser("invalid@abs.com","pass123EU");

    }

}
