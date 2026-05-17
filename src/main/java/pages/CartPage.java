package pages;

import com.microsoft.playwright.Page;

public class CartPage {
    private Page page;

    private String checkoutButton = "[data-test='checkout']";

    public CartPage(Page page) {
        this.page = page;
    }

    public void clickCheckout() {
        page.waitForLoadState(com.microsoft.playwright.options.LoadState.NETWORKIDLE);
        page.waitForSelector(checkoutButton);
        page.click(checkoutButton);
    }
}
