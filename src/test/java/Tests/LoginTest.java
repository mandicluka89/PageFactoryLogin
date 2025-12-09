package Tests;

import BaseTest.BaseTest;
import Pages.HomePage;
import Pages.PracticePage;
import Pages.TestLoginPage;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest extends BaseTest {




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

}

@Test
    public void userCanLogIn(){
    homePage.clickOnPracticeLink();
    practicePage.clickOnTestLoginPage();

    String validUsername = "student";
    String validPassword = "Password123";

    testLoginPage.inputUserName(validUsername);
    testLoginPage.inputPassword(validPassword);
    testLoginPage.clickOnSubmitButton();
}

@AfterMethod
    public void tearDown(){
    driver.manage().deleteAllCookies();
    driver.quit();
}

}
