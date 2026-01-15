package hooks;

import base.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;

public class Hooks {

    @Before
    public void beforeScenario(Scenario scenario) {
        ScenarioContext.setScenario(scenario);
        DriverManager.initDriver();
    }

    @After
    public void afterScenario() {
        DriverManager.quitDriver();
        ScenarioContext.clear();
    }
}
