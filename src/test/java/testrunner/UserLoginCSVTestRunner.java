package testrunner;

import config.LoginDataSet;
import config.Setup;
import org.json.simple.JSONObject;
import org.json.simple.parser.ParseException;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;
import utils.Utils;

import java.io.IOException;

public class UserLoginCSVTestRunner extends Setup {
    @Test(priority = 1,description = "Check if user can login with valid creds", dataProvider = "LoginDataSet", dataProviderClass = LoginDataSet.class, groups = "smoke")
    public void userLogin(String email, String password) throws IOException, ParseException {
        LoginPage loginPage=new LoginPage(driver);
        loginPage.doLogin(email,password);

        DashboardPage dashboardPage=new DashboardPage(driver);
        dashboardPage.logout();
    }
}
