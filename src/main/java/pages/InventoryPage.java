package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;

import java.util.ArrayList;
import java.util.List;

public class InventoryPage {
    private Page page;

    // Locators
    private String title = ".title";
    private String cartIcon = ".shopping_cart_link";
    private String sortDropdown = "[data-test='product-sort-container']";
    private String inventoryItemName = ".inventory_item_name";
    private String inventoryItemPrice = ".inventory_item_price";
    private String menuButton = "#react-burger-menu-btn";
    
    public InventoryPage(Page page) {
        this.page = page;
    }

    public String getTitle() {
        page.waitForSelector(title);
        return page.locator(title).textContent();
    }

    public void addProductToCart(String productName) {
        page.waitForLoadState(com.microsoft.playwright.options.LoadState.NETWORKIDLE);
        String addToCartLocator = String.format("//div[text()='%s']/ancestor::div[@class='inventory_item_description']//button[contains(@class, 'btn_inventory')]", productName);
        page.waitForSelector(addToCartLocator);
        page.click(addToCartLocator);
    }

    public void removeProductFromCart(String productName) {
        page.waitForLoadState(com.microsoft.playwright.options.LoadState.NETWORKIDLE);
        String removeLocator = String.format("//div[text()='%s']/ancestor::div[@class='inventory_item_description']//button[contains(@class, 'btn_inventory') and text()='Remove']", productName);
        page.waitForSelector(removeLocator);
        page.click(removeLocator);
    }

    public void goToCart() {
        page.waitForLoadState(com.microsoft.playwright.options.LoadState.NETWORKIDLE);
        page.waitForSelector(cartIcon);
        page.click(cartIcon);
    }

    public void selectSortOption(String optionValue) {
        page.waitForLoadState(com.microsoft.playwright.options.LoadState.NETWORKIDLE);
        page.waitForSelector(sortDropdown);
        page.locator(sortDropdown).selectOption(optionValue);
    }

    public List<String> getProductNames() {
        page.waitForSelector(inventoryItemName);
        Locator nameLocators = page.locator(inventoryItemName);
        List<String> names = new ArrayList<>();
        for (int i = 0; i < nameLocators.count(); i++) {
            names.add(nameLocators.nth(i).textContent());
        }
        return names;
    }

    public List<Double> getProductPrices() {
        page.waitForSelector(inventoryItemPrice);
        Locator priceLocators = page.locator(inventoryItemPrice);
        List<Double> prices = new ArrayList<>();
        for (int i = 0; i < priceLocators.count(); i++) {
            String priceText = priceLocators.nth(i).textContent().replace("$", "");
            prices.add(Double.parseDouble(priceText));
        }
        return prices;
    }
    
    public boolean isMenuButtonVisible() {
        return page.locator(menuButton).isVisible();
    }
}
