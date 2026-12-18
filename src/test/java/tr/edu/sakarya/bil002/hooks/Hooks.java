package tr.edu.sakarya.bil002.hooks;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import tr.edu.sakarya.bil002.driver.DriverFactory;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

public class Hooks {

    @Before
    public void setUp() {

        DriverFactory.initializeDriver();
    }

    @After
    public void tearDown(Scenario scenario) {

        try {

            if (scenario.isFailed() && DriverFactory.hasDriver()) {

                byte[] screenshot =
                        ((TakesScreenshot) DriverFactory.getDriver())
                                .getScreenshotAs(OutputType.BYTES);

                scenario.attach(
                        screenshot,
                        "image/png",
                        "Basarisiz senaryo"
                );

                Path directory = Paths.get(
                        "target",
                        "screenshots"
                );

                Files.createDirectories(directory);

                String fileName = scenario.getName()
                        .replaceAll("[^a-zA-Z0-9_-]", "_")
                        + "_" + UUID.randomUUID()
                        + ".png";

                Files.write(
                        directory.resolve(fileName),
                        screenshot
                );
            }

        } catch (Exception e) {

            scenario.log(
                    "Ekran goruntusu alinamadi: " + e.getMessage()
            );

        } finally {

            DriverFactory.quitDriver();
        }
    }
}