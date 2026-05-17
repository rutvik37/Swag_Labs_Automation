package base;

import com.microsoft.playwright.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ConfigReader;

import java.lang.reflect.Method;

public class BaseTest {
    private static ThreadLocal<Playwright> playwright = new ThreadLocal<>();
    private static ThreadLocal<Browser> browser = new ThreadLocal<>();
    private static ThreadLocal<BrowserContext> context = new ThreadLocal<>();
    private static ThreadLocal<Page> page = new ThreadLocal<>();

    public static Page getPage() {
        return page.get();
    }

    @BeforeMethod
    public void setUp(Method method) {
        playwright.set(Playwright.create());
        String browserName = ConfigReader.getProperty("browser");

        BrowserType.LaunchOptions launchOptions = new BrowserType.LaunchOptions()
                .setHeadless(false)
                .setSlowMo(800);

        switch (browserName.toLowerCase()) {
            case "chromium":
                browser.set(playwright.get().chromium().launch(launchOptions));
                break;
            case "firefox":
                browser.set(playwright.get().firefox().launch(launchOptions));
                break;
            case "webkit":
                browser.set(playwright.get().webkit().launch(launchOptions));
                break;
            default:
                throw new IllegalArgumentException("Invalid browser name: " + browserName);
        }

        context.set(browser.get().newContext());
        page.set(context.get().newPage());
        getPage().navigate(ConfigReader.getProperty("baseUrl"));
        getPage().waitForLoadState(com.microsoft.playwright.options.LoadState.NETWORKIDLE);
    }

    @AfterMethod
    public void tearDown() {
        if (page.get() != null) {
            page.get().close();
            page.remove();
        }
        if (context.get() != null) {
            context.get().close();
            context.remove();
        }
        if (browser.get() != null) {
            browser.get().close();
            browser.remove();
        }
        if (playwright.get() != null) {
            playwright.get().close();
            playwright.remove();
        }
    }

    // Method to allow tests to override context with specific viewport
    public void setupResponsiveContext(int width, int height) {
        // close default page and context
        getPage().close();
        context.get().close();

        Browser.NewContextOptions options = new Browser.NewContextOptions().setViewportSize(width, height);
        context.set(browser.get().newContext(options));
        page.set(context.get().newPage());
        getPage().navigate(ConfigReader.getProperty("baseUrl"));
        getPage().waitForLoadState(com.microsoft.playwright.options.LoadState.NETWORKIDLE);
    }
}
