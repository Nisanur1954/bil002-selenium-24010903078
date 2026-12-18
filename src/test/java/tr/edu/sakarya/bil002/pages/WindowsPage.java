package tr.edu.sakarya.bil002.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.Set;

public class WindowsPage extends BasePage {

    private final By newWindowLink =
            By.cssSelector("a[href='/windows/new']");

    private final By mainHeading = By.cssSelector("h3");

    private String mainWindow;

    public WindowsPage(WebDriver driver) {
        super(driver);
    }

    public void open() {

        openPage("/windows");
        waitForVisible(newWindowLink);

        mainWindow = driver.getWindowHandle();
    }

    public void openNewWindow() {

        click(newWindowLink);

        wait.until(
                ExpectedConditions.numberOfWindowsToBe(2)
        );
    }

    public int getWindowCount() {
        return driver.getWindowHandles().size();
    }

    public void switchToNewWindow() {

        Set<String> windows = driver.getWindowHandles();

        String newWindow = windows.stream()
                .filter(window -> !window.equals(mainWindow))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalStateException(
                                "Yeni pencere bulunamadi."
                        )
                );

        driver.switchTo().window(newWindow);

        waitForUrlContains("/windows/new");
    }

    public String getWindowHeading() {
        return getText(mainHeading);
    }

    public void closeNewWindowAndReturn() {

        if (driver.getWindowHandle().equals(mainWindow)) {

            throw new IllegalStateException(
                    "Ana pencere kapatilamaz."
            );
        }

        driver.close();

        driver.switchTo().window(mainWindow);

        wait.until(
                ExpectedConditions.numberOfWindowsToBe(1)
        );

        waitForVisible(newWindowLink);
    }
}