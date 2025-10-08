package testrunner;

import config.Setup;
import org.json.simple.JSONObject;
import org.json.simple.parser.ParseException;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;
import utils.Utils;

import java.io.IOException;

public class UserLoginTestRunner extends Setup {
    @Test(priority = 2,description = "Check if user can login with valid creds", groups = "smoke")
    public void userLogin() throws IOException, ParseException {
        LoginPage loginPage=new LoginPage(driver);
        JSONObject userObj= Utils.readJSONData("./src/test/resources/users.json");
        String userEmail=userObj.get("email").toString();
        String userPassword=userObj.get("password").toString();
        loginPage.doLogin(userEmail,userPassword);

        DashboardPage dashboardPage=new DashboardPage(driver);
        dashboardPage.logout();
    }
}
