package testrunner;

import config.Setup;
import org.json.simple.JSONObject;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;
import utils.Utils;

import java.io.IOException;

public class AdminLoginTestRunner extends Setup {
    @Test(priority = 1, description = "Check if admin can login successfully")
    public void adminLogin() throws IOException {
        LoginPage loginPage=new LoginPage(driver); //loaded driver
        loginPage.doLogin("admin@test.com","admin123");
//        String adminEmail=System.getProperty("email");
//        String adminPassword=System.getProperty("password");
//        loginPage.doLogin(adminEmail,adminPassword);
        DashboardPage dashboardPage=new DashboardPage(driver);
        Assert.assertEquals(dashboardPage.btnUserProfileIcon.get(0).isDisplayed(),true);
        String headerActual= driver.findElement(By.tagName("h2")).getText();
        String headerexpected="Admin Dashboard";
        Assert.assertEquals(headerActual,headerexpected);
        Utils.getToken(driver);
        //dashboardPage.logout();
    }

}
