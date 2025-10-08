package testrunner;

import config.Setup;
import org.json.simple.parser.ParseException;
import org.testng.annotations.Test;
import utils.Utils;

import java.io.IOException;

public class ProfileTestRunner extends Setup {
    @Test(priority = 1)
    public void viewProfile() throws InterruptedException, ParseException, IOException {
        Utils.setAuth(driver);
        Thread.sleep(2000);
        driver.get("https://dailyfinance.roadtocareer.net/user/bb46ecb3-f842-491c-9810-cf2809dd13e1");
    }
}
