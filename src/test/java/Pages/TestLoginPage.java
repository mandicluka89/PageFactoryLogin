package Pages;

import BaseTest.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TestLoginPage extends BaseTest {

   public TestLoginPage(){
       PageFactory.initElements(driver,this);
   }

   @FindBy(id = "username")
    public WebElement userNameField;

   @FindBy(id = "password")
    public WebElement passwordField;

   @FindBy(id = "submit")
    public WebElement submitButton;

   @FindBy(id = "error")
   public WebElement errorMessage;

   //------------------

    public void inputUserName(String username){
        userNameField.clear();
        userNameField.sendKeys(username);
    }

    public void inputPassword(String password){
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    public void clickOnSubmitButton(){
        submitButton.click();
    }

}
