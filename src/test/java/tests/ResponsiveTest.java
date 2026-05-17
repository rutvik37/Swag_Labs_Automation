package tests;

import base.BaseTest;
import com.aventstack.extentreports.Status;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.InventoryPage;
import pages.LoginPage;
import utils.ConfigReader;
import utils.DataUtil;
import utils.ExtentReportManager;

public class ResponsiveTest extends BaseTest {

    @Test(priority = 1)
    public void testDesktopViewport() {
        executeResponsiveFlow("Desktop", 1920, 1080);
    }

    @Test(priority = 2)
    public void testTabletViewport() {
        executeResponsiveFlow("Tablet", 768, 1024);
    }

    @Test(priority = 3)
    public void testMobileViewport() {
        executeResponsiveFlow("Mobile", 375, 812);
    }

    private void executeResponsiveFlow(String deviceType, int width, int height) {
        ExtentReportManager.getTest().log(Status.INFO, "Starting Responsive Validation for " + deviceType + " [Resolution: " + width + "x" + height + "]");
        
        // 1. Open website in specific viewport
        setupResponsiveContext(width, height);
        ExtentReportManager.getTest().log(Status.INFO, "Viewport resized successfully to " + width + "x" + height);

        // 2. Login successfully
        LoginPage loginPage = new LoginPage(getPage());
        Assert.assertTrue(loginPage.isLoginButtonVisible(), "Login page is not visible properly on " + deviceType);
        loginPage.login(ConfigReader.getProperty("username"), ConfigReader.getProperty("password"));
        ExtentReportManager.getTest().log(Status.INFO, "Login executed successfully on " + deviceType);

        // 3. Validate inventory/product listing page
        InventoryPage inventoryPage = new InventoryPage(getPage());
        Assert.assertEquals(inventoryPage.getTitle(), "Products", "Product page title mismatch on " + deviceType);
        Assert.assertTrue(inventoryPage.isMenuButtonVisible(), "Menu button is not accessible on " + deviceType);
        ExtentReportManager.getTest().log(Status.INFO, "Inventory page loaded and validated on " + deviceType);

        // 4. Add product to cart
        inventoryPage.addProductToCart("Sauce Labs Backpack");
        ExtentReportManager.getTest().log(Status.INFO, "Product added to cart on " + deviceType);

        // 5. Open cart
        inventoryPage.goToCart();
        ExtentReportManager.getTest().log(Status.INFO, "Navigated to Cart on " + deviceType);

        // 6. Proceed to checkout
        CartPage cartPage = new CartPage(getPage());
        cartPage.clickCheckout();
        ExtentReportManager.getTest().log(Status.INFO, "Proceeded to checkout on " + deviceType);

        // 7. Fill checkout information & 8. Complete checkout
        CheckoutPage checkoutPage = new CheckoutPage(getPage());
        String firstName = DataUtil.getRandomString(4, 6);
        String lastName = DataUtil.getRandomString(4, 6);
        String zipCode = DataUtil.getRandomDigits(6);
        checkoutPage.enterPersonalDetails(firstName, lastName, zipCode);
        checkoutPage.clickFinish();
        ExtentReportManager.getTest().log(Status.INFO, "Checkout form filled and submitted on " + deviceType);

        // 9. Validate successful order confirmation page
        String completeMessage = checkoutPage.getCompleteMessage();
        Assert.assertEquals(completeMessage, "Thank you for your order!", "Successful order message not displayed properly on " + deviceType);
        ExtentReportManager.getTest().log(Status.INFO, "Order confirmation validated successfully on " + deviceType);
        
        // 10. Logout or close browser properly
        getPage().click("#react-burger-menu-btn");
        getPage().waitForSelector("#logout_sidebar_link");
        getPage().click("#logout_sidebar_link");
        Assert.assertTrue(loginPage.isLoginButtonVisible(), "Logout failed on " + deviceType);
        ExtentReportManager.getTest().log(Status.INFO, "Logged out successfully. Final result: PASS on " + deviceType);
    }
}
