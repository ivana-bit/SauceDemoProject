package Pages;

import Base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class HomePage extends BaseTest {
    public HomePage(){
        PageFactory.initElements(driver,this);
    }

    @FindBy (id = "add-to-cart-sauce-labs-backpack")
    public WebElement addBackpackButton;
    @FindBy (className = "shopping_cart_link")
    public WebElement shoppingCartButton;
    @FindBy (className = "cart_item")
    public WebElement cartItem;

    @FindBy(className = "inventory_item")
    public List<WebElement> inventoryItemsList;

    @FindBy (className = "cart_item")
    public List<WebElement> catItemsList;

    @FindBy(id = "react-burger-menu-btn")
    public WebElement reactBurgerMenuButton;

    @FindBy(id = "logout_sidebar_link")
    public WebElement logoutLink;

    //----------------------

    public void clickOnShoppingCartButton(){
        shoppingCartButton.click();
    }

    public void pickItemToAddToCart(String inventoryName){
        for (WebElement item : inventoryItemsList){
            String name = item.findElement(By.className("inventory_item_name")).getText();

            if (name.equals(inventoryName)){
                item.findElement(By.tagName("button")).click();
                break;
            }
        }

    }
    //method to remove item from cart while still on HomePage
    public void removeItemFromHomepage(String inventoryName){
        for (WebElement item : inventoryItemsList){
            String name = item.findElement(By.className("inventory_item_name")).getText();

            if (name.equals(inventoryName)){
                item.findElement(By.tagName("button")).click();
                break;
            }
        }

    }
    //method to remove item from cart while in cart
    public void removeItemFromCart(String inventoryName){
        for (WebElement cartItem : catItemsList){
            String name = cartItem.findElement(By.className("inventory_item_name")).getText();

            if (name.equals(inventoryName)){
                cartItem.findElement(By.tagName("button")).click();
                break;
            }
        }

    }
    public void clickOnReactBurgerMenuButton(){
        reactBurgerMenuButton.click();
    }
    public void clickOnLogoutButton(){
        logoutLink.click();
    }

}
