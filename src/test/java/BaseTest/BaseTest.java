package BaseTest;

import Pages.HomePage;
import Pages.PracticePage;
import Pages.ProfilePage;
import Pages.TestLoginPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;

import java.io.IOException;
import java.time.Duration;

public class BaseTest {

    public static WebDriver driver;
    public WebDriverWait wait;

    public HomePage homePage;
    public PracticePage practicePage;
    public TestLoginPage testLoginPage;
    public ProfilePage profilePage;
    public Base.ExcelReader excelReader;




    @BeforeClass
    public void setUp() throws IOException {
        WebDriverManager.chromedriver().setup();
        excelReader = new Base.ExcelReader("WebTablesData.xlsx");
    }

}
