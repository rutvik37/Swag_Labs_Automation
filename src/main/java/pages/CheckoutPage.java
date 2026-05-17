package pages;

import com.microsoft.playwright.Page;

public class CheckoutPage {
    private Page page;

    // Locators
    private String firstNameInput = "[data-test='firstName']";
    private String lastNameInput = "[data-test='lastName']";
    private String zipCodeInput = "[data-test='postalCode']";
    private String continueButton = "[data-test='continue']";
    private String finishButton = "[data-test='finish']";
    private String completeHeader = ".complete-header";

    public CheckoutPage(Page page) {
        this.page = page;
    }

    public void enterPersonalDetails(String firstName, String lastName, String zipCode) {
        page.waitForLoadState(com.microsoft.playwright.options.LoadState.NETWORKIDLE);
        page.waitForSelector(firstNameInput);
        page.fill(firstNameInput, firstName);
        page.waitForSelector(lastNameInput);
        page.fill(lastNameInput, lastName);
        page.waitForSelector(zipCodeInput);
        page.fill(zipCodeInput, zipCode);
        page.waitForSelector(continueButton);
        page.click(continueButton);
    }

    public void clickFinish() {
        page.waitForLoadState(com.microsoft.playwright.options.LoadState.NETWORKIDLE);
        page.waitForSelector(finishButton);
        page.click(finishButton);
    }

    public String getCompleteMessage() {
        page.waitForSelector(completeHeader);
        return page.locator(completeHeader).textContent();
    }
}
