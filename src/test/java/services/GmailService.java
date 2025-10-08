package services;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import static io.restassured.RestAssured.given;

public class GmailService {
    Properties prop;
    public GmailService() throws IOException {
        prop=new Properties();
        FileInputStream fs=new FileInputStream("./src/test/resources/config.properties");
        prop.load(fs);
    }
    public String getGmailList() throws IOException {
        RestAssured.baseURI="https://gmail.googleapis.com";
        Response res= given().contentType("application/json")
                .header("Authorization","Bearer "+ prop.getProperty("token"))
                .when().get("/gmail/v1/users/me/messages");

        JsonPath jsonObj=res.jsonPath();
        String listId= jsonObj.get("messages[0].id");
        return listId;
    }
    public String readLatestEmail() throws IOException {
        GmailService gmailService=new GmailService();
        String messageId= gmailService.getGmailList();

        RestAssured.baseURI="https://gmail.googleapis.com";
        Response res= given().contentType("application/json")
                .header("Authorization","Bearer "+ prop.getProperty("token"))
                .when().get("/gmail/v1/users/me/messages/"+messageId);

        JsonPath jsonObj=res.jsonPath();
        String myEmail= jsonObj.get("snippet");
        return myEmail;
    }
}
