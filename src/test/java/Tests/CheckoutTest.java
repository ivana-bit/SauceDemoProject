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

public class CheckoutTest extends BaseTest {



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
    public void checkout() {

        loginPage.inputUsername(data.validUsername);
        loginPage.inputPassword(data.validPassword);
        loginPage.clickLogin();

        //assert the cart is empty
        String actualText = homePage.shoppingCartButton.getText();
        String emptyCartText = "";
        Assert.assertEquals(actualText, emptyCartText);


        homePage.pickItemToAddToCart(data.onesie);
        homePage.clickOnShoppingCartButton();

        String cartItem = checkoutPage.cartItem.getText();
        cartPage.clickOnCheckoutButton();


        checkoutPage.inputFirstName("Dana");
        checkoutPage.inputLastName("Danovic");
        checkoutPage.inputZipCode("36000");
        checkoutPage.clickContinue();

        //assert we have progressed to the checkout page
        String expectedURL = driver.getCurrentUrl();
        String actualURL ="https://www.saucedemo.com/checkout-step-two.html";
        Assert.assertEquals(expectedURL,actualURL);

        //assert that the added item is in the cart
        Assert.assertEquals(checkoutPage.cartItem.getText(),cartItem);

        checkoutPage.clickFinish();

        //assert the complete message is present
        //assert the checkout is complete and the back home button is visible
        Assert.assertTrue(checkoutPage.checkoutCompleteTitle.isDisplayed());
        Assert.assertTrue(checkoutPage.backHomeButton.isDisplayed());

        checkoutPage.clickOnBackHome();
    }

}
