package baseTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import pages.AccountCreatedPage;
import pages.AccountInfoPage;
import pages.HomePage;
import pages.SignupLoginPage;

public class BaseTest {

    protected WebDriver driver;
    protected HomePage homePage;
    protected SignupLoginPage signupLoginPage;
    protected AccountInfoPage accountInfoPage;
    protected AccountCreatedPage accountCreatedPage;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));
        homePage = new HomePage(driver);
    }

    @BeforeMethod
    public void navigateToBaseUrl() {
        driver.get("https://automationexercise.com/");
    }

    @AfterMethod
    public void logOut() {
        driver.manage().deleteAllCookies();
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}