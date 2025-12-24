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

        loginPage.inputUsername(data.validUsername);
        loginPage.inputPassword(data.validPassword);
        loginPage.clickLogin();
        //assert cart is empty
        String actualText = homePage.shoppingCartButton.getText();
        String expectedText = "";
        Assert.assertEquals(actualText,expectedText);

        homePage.pickItemToAddToCart(data.bikeLight);

        //assert there is 1 item in the cart from the homepage
        String oneItemInTheCart = homePage.shoppingCartButton.getText();
        String expectedNumberOne  = "1";

        homePage.clickOnShoppingCartButton();

        //assert one item is displayed on cart page
        Assert.assertEquals(oneItemInTheCart,expectedNumberOne);
        Assert.assertTrue(homePage.cartItem.isDisplayed());
        driver.navigate().back();

    }
    @Test
    public void removeOneItemFromTheCart(){

        loginPage.inputUsername(data.validUsername);
        loginPage.inputPassword(data.validPassword);
        loginPage.clickLogin();

        //assert cart is empty
        String actualText = homePage.shoppingCartButton.getText();
        String emptyCartText = "";
        Assert.assertEquals(actualText,emptyCartText);

        homePage.pickItemToAddToCart(data.bikeLight);

        //assert there is 1 item in the cart from the homepage
        String oneItemInTheCart = homePage.shoppingCartButton.getText();
        String expectedNumberOne  = "1";

        homePage.clickOnShoppingCartButton();

        //assert one item is displayed on cart page
        Assert.assertEquals(oneItemInTheCart,expectedNumberOne);
        Assert.assertTrue(homePage.cartItem.isDisplayed());

        homePage.removeItemFromCart(data.bikeLight);

        //assert there is no item
        Assert.assertEquals(actualText,emptyCartText);
    }
    @Test
    public void continueShoppingAfterAddingItemToTheCart(){
        loginPage.inputUsername(data.validUsername);
        loginPage.inputPassword(data.validPassword);
        loginPage.clickLogin();

        String actualText = homePage.shoppingCartButton.getText();
        String emptyCartText = "";
        Assert.assertEquals(actualText,emptyCartText);

        homePage.pickItemToAddToCart(data.bikeLight);

        String oneItemInTheCart = homePage.shoppingCartButton.getText();
        String expectedNumberOne  = "1";
        homePage.clickOnShoppingCartButton();
        Assert.assertEquals(oneItemInTheCart,expectedNumberOne);

        cartPage.clickOnContinueShoppingButton();

        //assert the url is back on homepage/inventory
        Assert.assertEquals(data.URLInventory,driver.getCurrentUrl());
    }

}
