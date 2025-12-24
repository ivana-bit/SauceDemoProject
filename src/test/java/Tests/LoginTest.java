package Tests;

import Base.BaseTest;
import Helpers.Data;
import Pages.HomePage;
import Pages.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import Helpers.Data.*;

import java.time.Duration;



public class LoginTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp(){

        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://www.saucedemo.com/");

        loginPage = new LoginPage();
        homePage = new HomePage();
        data = new Data(excelReader);
    }

    @Test
    public void validLoginTest(){

        loginPage.inputUsername(data.validUsername);
        loginPage.inputPassword(data.validPassword);
        loginPage.clickLogin();

        //assert we have progressed to the homepage/inventory url, title is displayed and shopping cart icon is visible
        Assert.assertEquals(data.URLInventory,driver.getCurrentUrl());
        Assert.assertTrue(driver.findElement(By.className("title")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.className("shopping_cart_link")).isDisplayed());
    }

    @Test
    public void userLockedOutLoginTest(){

        loginPage.inputUsername(data.invalidUsername);
        loginPage.inputPassword(data.validPassword);
        loginPage.clickLogin();

        //assert we have not changed the url
        Assert.assertEquals(data.URLLogin,driver.getCurrentUrl());

        //assert the error message is visible
        String actualErrorMessage = loginPage.errorMessage.getText();
        String expectedErrorMessage = "Epic sadface: Sorry, this user has been locked out.";
        Assert.assertEquals(expectedErrorMessage,actualErrorMessage);
    }
    @Test
    public void invalidLoginTest(){

        loginPage.inputUsername(data.validUsername);
        loginPage.inputPassword(data.invalidPassword);
        loginPage.clickLogin();

        //assert we have not changed the url
        Assert.assertEquals(data.URLLogin,driver.getCurrentUrl());

        //assert the error message is visible
        String expectedErrorMessage = "Epic sadface: Username and password do not match any user in this service";
        String actualErrorMessage = loginPage.errorMessage.getText();
        Assert.assertEquals(expectedErrorMessage,actualErrorMessage);
    }

    @Test public void logoutTest(){

        loginPage.inputUsername(data.validUsername);
        loginPage.inputPassword(data.validPassword);
        loginPage.clickLogin();

        //assert we have progressed to the homepage/inventory url, title is displayed and shopping cart icon is visible
        Assert.assertEquals(data.URLInventory,driver.getCurrentUrl());
        Assert.assertTrue(driver.findElement(By.className("title")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.className("shopping_cart_link")).isDisplayed());

        homePage.clickOnReactBurgerMenuButton();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.elementToBeClickable(homePage.logoutLink));

        homePage.clickOnLogoutButton();

        //assert we have logged out successfully and back on login page url, login logo is displayed and login button is visible
        Assert.assertTrue(driver.findElement(By.className("login_logo")).isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(),data.URLLogin);
        Assert.assertTrue(driver.findElement(By.id("login-button")).isDisplayed());
    }

}
