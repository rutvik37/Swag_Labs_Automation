package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;
import utils.ConfigReader;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortingTest extends BaseTest {

    @Test(priority = 1)
    public void testNameSortingValidation() {
        LoginPage loginPage = new LoginPage(getPage());
        loginPage.login(ConfigReader.getProperty("username"), ConfigReader.getProperty("password"));

        InventoryPage inventoryPage = new InventoryPage(getPage());
        
        inventoryPage.selectSortOption("za");
        inventoryPage.selectSortOption("az");
        
        List<String> actualNames = inventoryPage.getProductNames();
        List<String> expectedNames = new ArrayList<>(actualNames);
        Collections.sort(expectedNames);
        
        Assert.assertEquals(actualNames, expectedNames, "Products are not sorted alphabetically (A to Z).");
    }

    @Test(priority = 2)
    public void testPriceSortingValidation() {
        LoginPage loginPage = new LoginPage(getPage());
        loginPage.login(ConfigReader.getProperty("username"), ConfigReader.getProperty("password"));

        InventoryPage inventoryPage = new InventoryPage(getPage());
        
        inventoryPage.selectSortOption("lohi");
        
        List<Double> actualPrices = inventoryPage.getProductPrices();
        List<Double> expectedPrices = new ArrayList<>(actualPrices);
        Collections.sort(expectedPrices);
        
        Assert.assertEquals(actualPrices, expectedPrices, "Prices are not sorted from low to high.");
    }
}
