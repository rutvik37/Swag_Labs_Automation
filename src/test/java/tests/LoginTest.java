package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;
import utils.ConfigReader;

public class LoginTest extends BaseTest {

    @Test(priority = 1)
    public void testValidLogin() {
        LoginPage loginPage = new LoginPage(getPage());
        loginPage.login(ConfigReader.getProperty("username"), ConfigReader.getProperty("password"));

        InventoryPage inventoryPage = new InventoryPage(getPage());
        String title = inventoryPage.getTitle();
        Assert.assertEquals(title, "Products", "Inventory page did not open successfully.");
    }

    @Test(priority = 2)
    public void testInvalidLogin() {
        LoginPage loginPage = new LoginPage(getPage());
        loginPage.login("invalid_user", "invalid_password");

        String errorMessage = loginPage.getErrorMessage();
        Assert.assertTrue(errorMessage.contains("Epic sadface: Username and password do not match any user in this service"), "Error message not displayed as expected.");
    }

    @Test(priority = 3)
    public void testLockedOutUser() {
        LoginPage loginPage = new LoginPage(getPage());
        loginPage.login("locked_out_user", ConfigReader.getProperty("password"));

        String errorMessage = loginPage.getErrorMessage();
        Assert.assertTrue(errorMessage.contains("Epic sadface: Sorry, this user has been locked out."), "Locked user error message not displayed as expected.");
    }
}
