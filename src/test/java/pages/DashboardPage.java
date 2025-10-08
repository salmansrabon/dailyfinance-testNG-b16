package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class DashboardPage {
    @FindBy(css = "[type=button]")
    public List<WebElement> btnUserProfileIcon;
    @FindBy(css = "[role=menuitem]")
    public List<WebElement> btnMenuItem;

    public DashboardPage(WebDriver driver){
        PageFactory.initElements(driver,this);
    }
    public void logout(){
        btnUserProfileIcon.get(0).click(); //click on profile menu item
        btnMenuItem.get(1).click(); //click on logout button
    }
}
