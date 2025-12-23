package Tests;

import Base.BaseTest;
import Pages.CartPage;
import Pages.CheckoutPage;
import Pages.HomePage;
import Pages.LoginPage;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AddRemoveItem extends BaseTest {

    @BeforeMethod
    public void pageSetUp(){

        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://www.saucedemo.com/");

        loginPage = new LoginPage();
        homePage = new HomePage();
        cartPage = new CartPage();
        checkoutPage = new CheckoutPage();
    }

    @Test
    public void addOneItemToTheCart(){

        String validUsername = excelReader.getStringData("UserData",1,1);
        String validPassword = excelReader.getStringData("UserData", 1,2);

        loginPage.inputUsername(validUsername);
        loginPage.inputPassword(validPassword);
        loginPage.clickLogin();

        String actualText = homePage.shoppingCartButton.getText();
        String expectedText = "";
        Assert.assertEquals(actualText,expectedText);

        String backpack = excelReader.getStringData("Inventory",1,0);
        String bikeLight = excelReader.getStringData("Inventory",2,0);
        String boltTShirt = excelReader.getStringData("Inventory",3,0);
        String fleeceJacket = excelReader.getStringData("Inventory",4,0);
        String onesie = excelReader.getStringData("Inventory",5,0);
        String testTShirt = excelReader.getStringData("Inventory",5,0);

        homePage.pickItemToAddToCart(bikeLight);

        String oneItemInTheCart = homePage.shoppingCartButton.getText();
        String expectedNumberOne  = "1";
        homePage.clickOnShoppingCartButton();
        Assert.assertEquals(oneItemInTheCart,expectedNumberOne);
        Assert.assertTrue(homePage.cartItem.isDisplayed());
        driver.navigate().back();

    }
    @Test
    public void removeOneItemFromTheCart(){

        String validUsername = excelReader.getStringData("UserData",1,1);
        String validPassword = excelReader.getStringData("UserData", 1,2);

        loginPage.inputUsername(validUsername);
        loginPage.inputPassword(validPassword);
        loginPage.clickLogin();

        String actualText = homePage.shoppingCartButton.getText();
        String emptyCartText = "";
        Assert.assertEquals(actualText,emptyCartText);

        String backpack = excelReader.getStringData("Inventory",1,0);
        String bikeLight = excelReader.getStringData("Inventory",2,0);
        String boltTShirt = excelReader.getStringData("Inventory",3,0);
        String fleeceJacket = excelReader.getStringData("Inventory",4,0);
        String onesie = excelReader.getStringData("Inventory",5,0);
        String testTShirt = excelReader.getStringData("Inventory",5,0);

        homePage.pickItemToAddToCart(bikeLight);

        String oneItemInTheCart = homePage.shoppingCartButton.getText();
        String expectedNumberOne  = "1";
        homePage.clickOnShoppingCartButton();
        Assert.assertEquals(oneItemInTheCart,expectedNumberOne);
        Assert.assertTrue(homePage.cartItem.isDisplayed());

        homePage.removeItemFromCart(bikeLight);

        Assert.assertEquals(actualText,emptyCartText);
    }

}
