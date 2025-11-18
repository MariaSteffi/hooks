package hooks;

import drivers.insdriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;

public class Hooks {

    @Before
    public void beforeScenario(Scenario scenario) {
        System.out.println("===== Scenario Started: " + scenario.getName() + " =====");
        insdriver.getDriver();  // Start driver
    }

    @After
    public void afterScenario(Scenario scenario) {
        WebDriver driver = insdriver.getDriver();

        // Screenshot must happen BEFORE quitting the driver
        if (scenario.isFailed()) {
            try {
                Thread.sleep(1000); // Small wait to ensure page updates
            } catch (InterruptedException e) {
                System.out.println("❌ Sleep interrupted: " + e.getMessage());
            }
            System.out.println("❌ Scenario Failed — Capturing Screenshot...");

            // Attach screenshot to Cucumber report
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "Failure Screenshot");

            // Save screenshot to local folder
            saveScreenshotToFile(driver, scenario);
        }

        insdriver.quitDriver();
        System.out.println("===== Scenario Ended =====");
    }

    // Save Screenshot to /screenshots folder
    private void saveScreenshotToFile(WebDriver driver, Scenario scenario) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File folder = new File("screenshots");
            if (!folder.exists()) {
                folder.mkdir();
            }

            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
            String scenarioName = scenario.getName().replaceAll("[^a-zA-Z0-9]", "_");
            File dest = new File(folder, scenarioName + "_" + timestamp + ".png");

            FileUtils.copyFile(src, dest);
            System.out.println("📁 Screenshot saved: " + dest.getAbsolutePath());
        } catch (IOException e) {
            System.out.println("❌ Error saving screenshot: " + e.getMessage());
        }
    }
}
