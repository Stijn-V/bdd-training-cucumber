package be.stijnv.steps;

import be.stijnv.utils.ProjectConstants;
import be.stijnv.utils.webdriver.ProjectWebDriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class CucumberHooks {

    @Before
    public void openBrowser() {
        ProjectWebDriverManager.getInstance().getWebDriver().get(ProjectConstants.BASE_URL);
    }

    @After
    public void closeBrowser() {
        ProjectWebDriverManager.getInstance().removeWebDriver();
    }
}
