package tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import io.qameta.allure.Step;
import io.qameta.allure.testng.AllureTestNg;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.ITestContext;
import org.testng.annotations.*;
import utils.PropertyReader;
import utils.TestListener;

import java.util.HashMap;
import java.util.Map;

import static com.codeborne.selenide.WebDriverRunner.clearBrowserCache;
import static pages.BasePage.DOWNLOAD_DIR_PATH;

@Listeners({AllureTestNg.class, TestListener.class})
public class BaseTest {
    @Step("Запуск браузера {browser}")
    @BeforeMethod
    @Parameters({"browser"})
    public void startDriver(@Optional("chrome") String browser, ITestContext context) {
        if (browser.equalsIgnoreCase("chrome")) {
            startChrome();
        } else if (browser.equalsIgnoreCase("firefox")) {
            startFirefox();
        }
    }

    @Step("Закрытие браузера")
    @AfterMethod
    public void closeDriver() {
        clearBrowserCache();
        Selenide.closeWebDriver();
    }

    private void startChrome() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.headless = true;
        Configuration.timeout = 30_000;
        Configuration.baseUrl = PropertyReader.getProperty("Skyrexio_selenium.baseUrl");
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> chromePrefs = new HashMap<>();
        chromePrefs.put("download.default_directory", DOWNLOAD_DIR_PATH);
        chromePrefs.put("download.prompt_for_download", false);
        options.setExperimentalOption("prefs", chromePrefs);
        Configuration.browserCapabilities = options;
    }

    private void startFirefox() {
        Configuration.browser = "firefox";
        Configuration.browserSize = "1920x1080";
        Configuration.headless = true;
        Configuration.timeout = 30_000;
        Configuration.baseUrl = PropertyReader.getProperty("Skyrexio_selenium.baseUrl");
        FirefoxOptions options = new FirefoxOptions();
        options.addPreference("browser.download.folderList", 2);
        options.addPreference("browser.download.dir", DOWNLOAD_DIR_PATH);
        options.addPreference("browser.download.manager.showWhenStarting", false);
        options.addPreference("browser.helperApps.neverAsk.saveToDisk", "application/pdf,application/octet-stream,text/plain");
        options.addPreference("browser.download.panel.shown", false);
        options.addPreference("pdfjs.disabled", true);
        Configuration.browserCapabilities = options;
    }
}
