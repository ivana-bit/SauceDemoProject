package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage extends BaseTest {
    public CheckoutPage(){
        PageFactory.initElements(driver,this);
    }

    @FindBy(id = "first-name")
    public WebElement firstNameField;

    @FindBy(id = "last-name")
    public WebElement lastNameField;

    @FindBy(id = "postal-code")
    public WebElement postalCodeField;

    @FindBy(id = "continue")
    public WebElement continueButton;

    @FindBy(className = "inventory_item_name")
    public WebElement cartItem;

    @FindBy (id = "finish")
    public WebElement finishButton;

    @FindBy(className = "title")
    public WebElement checkoutCompleteTitle;

    @FindBy (id = "back-to-products")
    public WebElement backHomeButton;

    //---------------------------------


    public void inputFirstName(String firstName){
        firstNameField.clear();
        firstNameField.sendKeys(firstName);
    }

    public void inputLastName(String lastName){
        lastNameField.clear();
        lastNameField.sendKeys(lastName);
    }

    public void inputZipCode(String zipCode){
        postalCodeField.clear();
        postalCodeField.sendKeys(zipCode);
    }
    public void clickContinue(){
        continueButton.click();
    }
    public void clickFinish(){
        finishButton.click();
    }
    public void clickOnBackHome(){
        backHomeButton.click();
    }

}
