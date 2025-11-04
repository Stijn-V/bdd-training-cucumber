package be.stijnv.steps;

import be.stijnv.pages.HomePage;
import be.stijnv.pages.SearchPage;
import be.stijnv.utils.webdriver.ProjectWebDriverManager;
import io.cucumber.java.en.*;
import org.openqa.selenium.support.PageFactory;

import static org.assertj.core.api.Assertions.assertThat;

public class StepDefinitions {

    public StepDefinitions() {
        PageFactory.initElements(ProjectWebDriverManager.getInstance().getWebDriver(), HomePage.class);
        PageFactory.initElements(ProjectWebDriverManager.getInstance().getWebDriver(), SearchPage.class);
    }

    @Given("an example scenario")
    public void anExampleScenario() {
    }

    @When("all step definitions are implemented")
    public void allStepDefinitionsAreImplemented() {
    }

    @Then("the scenario passes")
    public void theScenarioPasses() {
    }

}
