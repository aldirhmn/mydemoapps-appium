package utils;
import hooks.ScenarioContext;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import base.DriverManager;

import java.nio.file.Files;
import java.nio.file.Path;

public class ScreenshotUtil {

    public static void capture(String stepName) {
        try {
            Scenario scenario = ScenarioContext.getScenario();

            byte[] screenshot =
                    ((TakesScreenshot) DriverManager.getDriver())
                            .getScreenshotAs(OutputType.BYTES);

            scenario.attach(screenshot, "image/png", stepName);

            Path path = Path.of(
                    "target/screenshots/steps",
                    stepName.replaceAll(" ", "_") + ".png"
            );

            Files.createDirectories(path.getParent());
            Files.write(path, screenshot);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
