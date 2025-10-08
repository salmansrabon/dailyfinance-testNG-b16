package testrunner;

import com.github.javafaker.Faker;
import config.Setup;
import config.UserModel;
import org.json.simple.JSONObject;
import org.json.simple.parser.ParseException;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.SignupPage;
import services.GmailService;
import utils.Utils;

import java.io.IOException;

public class SignupTestRunner extends Setup {

    @Test(priority = 1, description = "Check if user is registered successfully by filling up all fields")
    public void userRegistration() throws IOException, ParseException {
        SignupPage signupPage=new SignupPage(driver);
        GmailService gmailService=new GmailService();
        Utils.scroll(driver,500);
        signupPage.linkRegister.click();
        Faker faker=new Faker();
        String firstname=faker.name().firstName();
        String lastname=faker.name().lastName();
        String email="salmansrabon+"+Utils.randomId(10000,99999)+"@gmail.com";
        String password="1234";
        String phoneNumber="0130"+ Utils.randomId(1000000,9999999);
        String address=faker.country().capital();

        UserModel userModel=new UserModel();
        userModel.setFirstname(firstname);
        userModel.setLastname(lastname);
        userModel.setEmail(email);
        userModel.setPassword(password);
        userModel.setPhonenumber(phoneNumber);
        userModel.setAddress(address);
        signupPage.doSignup(userModel);

        JSONObject jsonObject=new JSONObject();
        jsonObject.put("firstName",firstname);
        jsonObject.put("lastName",lastname);
        jsonObject.put("email",email);
        jsonObject.put("password",password);
        try{
            Utils.saveJSONData(jsonObject,"./src/test/resources/users.json");
            System.out.println("Data saved successfully!");
            Thread.sleep(5000);
            String myEmail= gmailService.readLatestEmail();
            System.out.println(myEmail);

            Assert.assertTrue(myEmail.contains("Welcome to our platform"));

        }
        catch (Exception ex){
            System.out.println("Not saved "+ex);
        }

    }
    //@Test(priority = 2, description = "User reg only mandatory fields", groups = "smoke")
    public void userRegistrationOptional() throws InterruptedException {
        SignupPage signupPage=new SignupPage(driver);
        Utils.scroll(driver,500);
        signupPage.linkRegister.click();
        Faker faker=new Faker();
        String firstname=faker.name().firstName();
        String email="salmansrabon+"+Utils.randomId(10000,99999)+"@gmail.com";
        String password="1234";
        String phoneNumber="0130"+ Utils.randomId(1000000,9999999);

        UserModel userModel=new UserModel();
        userModel.setFirstname(firstname);
        userModel.setEmail(email);
        userModel.setPassword(password);
        userModel.setPhonenumber(phoneNumber);
        signupPage.doSignup(userModel);

        //Thread.sleep(20000);

        JSONObject jsonObject=new JSONObject();
        jsonObject.put("firstName",firstname);
        jsonObject.put("email",email);
        jsonObject.put("password",password);
        jsonObject.put("phonenumber",phoneNumber);
        try{
            Utils.saveJSONData(jsonObject,"./src/test/resources/users.json");
            System.out.println("Data saved successfully!");
        }
        catch (Exception ex){
            System.out.println("Not saved "+ex);
        }
    }
}
