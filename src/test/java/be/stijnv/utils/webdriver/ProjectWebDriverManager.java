package be.stijnv.utils.webdriver;

import be.stijnv.utils.ProjectConstants;
import io.github.bonigarcia.wdm.config.DriverManagerType;
import io.github.bonigarcia.wdm.managers.ChromeDriverManager;
import io.github.bonigarcia.wdm.managers.EdgeDriverManager;
import io.github.bonigarcia.wdm.managers.FirefoxDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;

public class ProjectWebDriverManager {

    private static final ProjectWebDriverManager instance = new ProjectWebDriverManager();
    private static WebDriver driver = null;

    private ProjectWebDriverManager() {}

    public static ProjectWebDriverManager getInstance() {
        return instance;
    }

    public WebDriver getWebDriver() {
        if (driver == null)
            initWebDriver(ProjectConstants.DEFAULT_BROWSER);
        return driver;
    }

    public WebDriver getWebDriver(String browserName) {
        initWebDriver(browserName);
        return driver;
    }

    private void initWebDriver(String browserName) {

        // Configures requested browser driver, for any invalid input the default is Chrome
        switch (browserName.toLowerCase()) {
            case ("edge"):
                EdgeDriverManager.getInstance(DriverManagerType.EDGE).setup();
                EdgeOptions edgeSettings = new EdgeOptions();
                edgeSettings.setScriptTimeout(Duration.ofSeconds(60));
                edgeSettings.setPageLoadTimeout(Duration.ofSeconds(60));
                driver = new EdgeDriver(edgeSettings);
                break;

            case("firefox"):
                FirefoxDriverManager.getInstance(DriverManagerType.FIREFOX).setup();
                FirefoxOptions firefoxSettings = new FirefoxOptions();
                firefoxSettings.setScriptTimeout(Duration.ofSeconds(60));
                firefoxSettings.setPageLoadTimeout(Duration.ofSeconds(60));
                driver = new FirefoxDriver(firefoxSettings);
                break;

            default: // == "chrome"
                ChromeDriverManager.getInstance(DriverManagerType.CHROME).setup();
                ChromeOptions chromeSettings = new ChromeOptions();
                chromeSettings.setScriptTimeout(Duration.ofSeconds(60));
                chromeSettings.setPageLoadTimeout(Duration.ofSeconds(60));
                driver = new ChromeDriver(chromeSettings);
                break;
        }

        // Additional browser settings
        driver.manage().deleteAllCookies();
        driver.manage().window().maximize();

    }

    public void removeWebDriver() {
        driver.quit();
        driver = null;
    }
}
