package Tests;

import BaseTest.BaseTest;
import Pages.HomePage;
import Pages.PracticePage;
import Pages.ProfilePage;
import Pages.TestLoginPage;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginWithExcelTest extends BaseTest {


    @BeforeMethod
    public void pageSetUp(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.navigate().to("https://practicetestautomation.com/");

        homePage = new HomePage();
        practicePage = new PracticePage();
        testLoginPage = new TestLoginPage();
        profilePage = new ProfilePage();

    }

    @Test
    public void userCanLogIn(){

        String validUsername = excelReader.getStringData("LoginData",1,0);
        String validPassword = excelReader.getStringData("LoginData",1,1);

        homePage.clickOnPracticeLink();
        practicePage.clickOnTestLoginPage();

        testLoginPage.inputUserName(validUsername);
        testLoginPage.inputPassword(validPassword);
        testLoginPage.clickOnSubmitButton();

        String expectedUrl = excelReader.getStringData("LoginData",1,4);
        String actualUrl = driver.getCurrentUrl();

        Assert.assertEquals(actualUrl,expectedUrl);

        Assert.assertTrue(profilePage.logOutButton.isDisplayed());
        Assert.assertTrue(profilePage.loginMessageText().contains(validUsername));

    }

    @Test
    public void userCantLogInWithInvalidUsername(){

        String invalidUsername = excelReader.getStringData("LoginData",1,2);
        String validPassword = excelReader.getStringData("LoginData",1,1);

        homePage.clickOnPracticeLink();
        practicePage.clickOnTestLoginPage();

        testLoginPage.inputUserName(invalidUsername);
        testLoginPage.inputPassword(validPassword);
        testLoginPage.clickOnSubmitButton();

        String expectedUrl = excelReader.getStringData("LoginData",1,5);
        String actualUrl = driver.getCurrentUrl();

        wait.until(ExpectedConditions.visibilityOf(testLoginPage.errorMessage));
        String expectedErrorUsernameMessage = excelReader.getStringData("LoginData",1,6);
        String actualErrorUsernameMessage = testLoginPage.errorMessage.getText();

        Assert.assertEquals(actualUrl,expectedUrl);
        Assert.assertEquals(actualErrorUsernameMessage,expectedErrorUsernameMessage);

    }

    @Test
    public void userCantLogInWithInvalidPassword() {
        String validUsername = excelReader.getStringData("LoginData", 1, 0);
        String invalidPassword = excelReader.getStringData("LoginData", 1, 3);

        homePage.clickOnPracticeLink();
        practicePage.clickOnTestLoginPage();

        testLoginPage.inputUserName(validUsername);
        testLoginPage.inputPassword(invalidPassword);
        testLoginPage.clickOnSubmitButton();

        String expectedUrl = excelReader.getStringData("LoginData", 1, 5);
        String actualUrl = driver.getCurrentUrl();

        String expectedErrorPasswordMessage = excelReader.getStringData("LoginData", 1, 7);
        wait.until(ExpectedConditions.visibilityOf(testLoginPage.errorMessage));
        String actualPasswordMessage = testLoginPage.errorMessage.getText();

        Assert.assertEquals(actualUrl, expectedUrl);
        Assert.assertEquals(actualPasswordMessage, expectedErrorPasswordMessage);

    }

    @AfterMethod
    public void tearDown(){
        driver.manage().deleteAllCookies();
        driver.quit();
    }


}
