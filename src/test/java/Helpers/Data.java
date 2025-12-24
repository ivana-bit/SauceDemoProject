package Helpers;

import Base.ExcelReader;

public class Data {

    public String backpack;
    public String bikeLight;
    public String boltTShirt;
    public String fleeceJacket;
    public String onesie;
    public String testTShirt;

    public String validUsername;
    public String validPassword;
    public String invalidUsername;
    public String invalidPassword;

    public String URLInventory;
    public String URLLogin;

    public Data(ExcelReader excelReader) {

        // Inventory data
        backpack = excelReader.getStringData("Inventory", 1, 0);
        bikeLight = excelReader.getStringData("Inventory", 2, 0);
        boltTShirt = excelReader.getStringData("Inventory", 3, 0);
        fleeceJacket = excelReader.getStringData("Inventory", 4, 0);
        onesie = excelReader.getStringData("Inventory", 5, 0);
        testTShirt = excelReader.getStringData("Inventory", 6, 0);

        // User data
        validUsername = excelReader.getStringData("UserData", 1, 1);
        validPassword = excelReader.getStringData("UserData", 1, 2);
        invalidUsername = excelReader.getStringData("UserData", 2, 1);
        invalidPassword = excelReader.getStringData("UserData", 3, 2);

        // URLs
        URLInventory = excelReader.getStringData("UserData", 1, 3);
        URLLogin = excelReader.getStringData("UserData", 2, 3);
    }
}
