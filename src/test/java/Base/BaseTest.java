package Base;

import Helpers.Data;
import Pages.CartPage;
import Pages.CheckoutPage;
import Pages.HomePage;
import Pages.LoginPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import Helpers.Data.*;

import java.io.IOException;

public class BaseTest {

    public static WebDriver driver;
    public ExcelReader excelReader;
    public LoginPage loginPage;
    public HomePage homePage;
    public CartPage cartPage;
    public CheckoutPage checkoutPage;
    public Data data;

    @BeforeClass
    public void setUp() throws IOException {

        WebDriverManager.edgedriver().setup();
       excelReader = new ExcelReader("C:\\Users\\pedja\\IdeaProjects\\SauceDemoProject\\src\\test\\java\\SauceDemoDatabase.xlsx");
       data = new Data(excelReader);

    }

    @AfterClass
    public void tearDown() throws IOException {
        driver.quit();
    }
}