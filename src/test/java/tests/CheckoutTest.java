package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.InventoryPage;
import pages.LoginPage;
import utils.ConfigReader;
import utils.DataUtil;

public class CheckoutTest extends BaseTest {

    @Test
    public void testProductPurchaseFlow() {
        LoginPage loginPage = new LoginPage(getPage());
        loginPage.login(ConfigReader.getProperty("username"), ConfigReader.getProperty("password"));

        InventoryPage inventoryPage = new InventoryPage(getPage());
        
        // Add one product
        inventoryPage.addProductToCart("Sauce Labs Backpack");
        
        // Remove product
        inventoryPage.removeProductFromCart("Sauce Labs Backpack");
        
        // Add another product
        inventoryPage.addProductToCart("Sauce Labs Bike Light");
        
        // Open cart
        inventoryPage.goToCart();

        CartPage cartPage = new CartPage(getPage());
        cartPage.clickCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(getPage());
        String firstName = DataUtil.getRandomString(4, 6);
        String lastName = DataUtil.getRandomString(4, 6);
        String zipCode = DataUtil.getRandomDigits(6);
        checkoutPage.enterPersonalDetails(firstName, lastName, zipCode);
        checkoutPage.clickFinish();

        String completeMessage = checkoutPage.getCompleteMessage();
        Assert.assertEquals(completeMessage, "Thank you for your order!", "Successful order message not displayed properly.");
    }
}
