package tr.edu.sakarya.bil002.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;

public final class DriverFactory {

    private static final ThreadLocal<WebDriver> DRIVER =
            new ThreadLocal<>();

    private DriverFactory() {
    }

    public static void initializeDriver() {

        if (DRIVER.get() != null) {
            return;
        }

        String browser = System.getProperty(
                "browser", "firefox"
        ).trim().toLowerCase(java.util.Locale.ROOT);

        boolean headless = Boolean.parseBoolean(
                System.getProperty("headless", "false")
        );

        WebDriver driver;

        switch (browser) {

            case "chrome":

                ChromeOptions chromeOptions =
                        new ChromeOptions();

                chromeOptions.addArguments(
                        "--window-size=1920,1080",
                        "--disable-notifications"
                );

                if (headless) {
                    chromeOptions.addArguments("--headless=new");
                }

                driver = new ChromeDriver(chromeOptions);

                break;

            case "firefox":

                FirefoxOptions firefoxOptions = new FirefoxOptions();

                if (headless) {
                    firefoxOptions.addArguments("-headless");
                }

                driver = new FirefoxDriver(firefoxOptions);

                driver.manage().window().setSize(
                        new org.openqa.selenium.Dimension(1920, 1080)
                );

                break;

            case "edge":

                EdgeOptions edgeOptions =
                        new EdgeOptions();

                edgeOptions.addArguments(
                        "--window-size=1920,1080",
                        "--disable-notifications"
                );

                if (headless) {
                    edgeOptions.addArguments("--headless=new");
                }

                driver = new EdgeDriver(edgeOptions);

                break;

            default:

                throw new IllegalArgumentException(
                        "Desteklenmeyen tarayici: " + browser
                );
        }

        DRIVER.set(driver);

        driver.manage().timeouts()
                .implicitlyWait(Duration.ZERO);

        driver.manage().timeouts()
                .pageLoadTimeout(Duration.ofSeconds(45));

        driver.manage().timeouts()
                .scriptTimeout(Duration.ofSeconds(30));
    }

    public static WebDriver getDriver() {

        WebDriver driver = DRIVER.get();

        if (driver == null) {

            throw new IllegalStateException(
                    "WebDriver henuz baslatilmadi."
            );
        }

        return driver;
    }

    public static boolean hasDriver() {

        return DRIVER.get() != null;
    }

    public static void quitDriver() {

        WebDriver driver = DRIVER.get();

        if (driver != null) {

            try {

                driver.quit();

            } finally {

                DRIVER.remove();
            }
        }
    }
}
