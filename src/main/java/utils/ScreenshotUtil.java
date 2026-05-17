package utils;

import com.microsoft.playwright.Page;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.io.File;

public class ScreenshotUtil {
    public static String takeScreenshot(Page page, String testName) {
        File screenshotDir = new File(System.getProperty("user.dir") + "/screenshots");
        if (!screenshotDir.exists()) {
            screenshotDir.mkdirs();
        }

        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String path = System.getProperty("user.dir") + "/screenshots/" + testName + "_" + timestamp + ".png";
        
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(path)).setFullPage(true));
        
        return path;
    }
}
