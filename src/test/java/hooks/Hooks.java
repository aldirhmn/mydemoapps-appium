package hooks;

import base.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.annotations.AfterSuite;
import utils.ScreenshotUtil;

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

        ScreenshotUtil.capture("Final_State");
//        DriverManager.quitDriver();
        ScenarioContext.clear();
    }

    @AfterSuite(alwaysRun = true)
    public void tearDownSuite() {
        DriverManager.quitDriver();
    }

}
