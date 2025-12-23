package Base;

import Pages.CartPage;
import Pages.CheckoutPage;
import Pages.HomePage;
import Pages.LoginPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;

import java.io.IOException;

public class BaseTest {

    public static WebDriver driver;
    public ExcelReader excelReader;
    public LoginPage loginPage;
    public HomePage homePage;
    public CartPage cartPage;
    public CheckoutPage checkoutPage;

    @BeforeClass
    public void setUp() throws IOException {

        WebDriverManager.edgedriver().setup();
       excelReader = new ExcelReader("C:\\Users\\pedja\\IdeaProjects\\SauceDemoProject\\src\\test\\java\\SauceDemoDatabase.xlsx");


    }
}
