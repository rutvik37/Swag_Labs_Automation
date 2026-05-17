package pages;

import com.microsoft.playwright.Page;

public class LoginPage {
    private Page page;

    // Locators
    private String usernameInput = "[data-test='username']";
    private String passwordInput = "[data-test='password']";
    private String loginButton = "[data-test='login-button']";
    private String errorMessage = "[data-test='error']";

    public LoginPage(Page page) {
        this.page = page;
    }

    public void login(String username, String password) {
        page.waitForLoadState(com.microsoft.playwright.options.LoadState.NETWORKIDLE);
        page.waitForSelector(usernameInput);
        page.fill(usernameInput, username);
        page.waitForSelector(passwordInput);
        page.fill(passwordInput, password);
        page.waitForSelector(loginButton);
        page.click(loginButton);
    }

    public String getErrorMessage() {
        page.waitForSelector(errorMessage);
        return page.locator(errorMessage).textContent();
    }
    
    public boolean isLoginButtonVisible() {
        return page.locator(loginButton).isVisible();
    }
}
