package Tests;

import Base.BaseTest;
import Pages.HomePage;
import Pages.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Objects;

public class LoginTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp(){

        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://www.saucedemo.com/");

        loginPage = new LoginPage();
        homePage = new HomePage();

    }

    @Test
    public void validLoginTest(){

        String validUsername = excelReader.getStringData("UserData",1,1);
        String validPassword = excelReader.getStringData("UserData", 1,2);

        loginPage.inputUsername(validUsername);
        loginPage.inputPassword(validPassword);
        loginPage.clickLogin();

        String expectedURL = excelReader.getStringData("UserData", 1,3);
        String actualURL = driver.getCurrentUrl();

        Assert.assertEquals(expectedURL,actualURL);
        Assert.assertTrue(driver.findElement(By.className("title")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.className("shopping_cart_link")).isDisplayed());
    }

    @Test
    public void userLockedOutLoginTest(){

        String invalidUsername = excelReader.getStringData("UserData",2,1);
        String validPassword = excelReader.getStringData("UserData", 2,2);

        loginPage.inputUsername(invalidUsername);
        loginPage.inputPassword(validPassword);
        loginPage.clickLogin();

        String expectedURL = excelReader.getStringData("UserData", 2,3);
        String actualURL = driver.getCurrentUrl();
        Assert.assertEquals(expectedURL,actualURL);

        String actualErrorMessage = loginPage.errorMessage.getText();
        String expectedErrorMessage = "Epic sadface: Sorry, this user has been locked out.";
        Assert.assertEquals(expectedErrorMessage,actualErrorMessage);

    }
    @Test
    public void invalidLoginTest(){

        String validUsername = excelReader.getStringData("UserData",3,1);
        String invalidPassword = excelReader.getStringData("UserData", 3,2);

        loginPage.inputUsername(validUsername);
        loginPage.inputPassword(invalidPassword);
        loginPage.clickLogin();


        String expectedURL = excelReader.getStringData("UserData", 3,3);
        String actualURL = driver.getCurrentUrl();
        Assert.assertEquals(expectedURL,actualURL);

        String expectedErrorMessage = "Epic sadface: Username and password do not match any user in this service";
        String actualErrorMessage = loginPage.errorMessage.getText();
        Assert.assertEquals(expectedErrorMessage,actualErrorMessage);
    }

    @Test public void logoutTest(){

        String validUsername = excelReader.getStringData("UserData",1,1);
        String validPassword = excelReader.getStringData("UserData", 1,2);

        loginPage.inputUsername(validUsername);
        loginPage.inputPassword(validPassword);
        loginPage.clickLogin();

        String expectedURL = excelReader.getStringData("UserData", 1,3);
        String actualURL = driver.getCurrentUrl();

        Assert.assertEquals(expectedURL,actualURL);
        Assert.assertTrue(driver.findElement(By.className("title")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.className("shopping_cart_link")).isDisplayed());

        homePage.clickOnReactBurgerMenuButton();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.elementToBeClickable(homePage.logoutLink));

        homePage.clickOnLogoutButton();

        Assert.assertTrue(driver.findElement(By.className("login_logo")).isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(),"https://www.saucedemo.com/");
        Assert.assertTrue(driver.findElement(By.id("login-button")).isDisplayed());
    }

}
