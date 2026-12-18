package tr.edu.sakarya.bil002.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DynamicLoadingPage extends BasePage {

    private final By startButton =
            By.cssSelector("#start button");

    private final By loadingIndicator =
            By.id("loading");

    private final By resultText =
            By.cssSelector("#finish h4");

    public DynamicLoadingPage(WebDriver driver) {
        super(driver);
    }

    public void openExample(int exampleNumber) {

        if (exampleNumber != 1 && exampleNumber != 2) {
            throw new IllegalArgumentException(
                    "Gecersiz ornek numarasi: " + exampleNumber
            );
        }

        openPage("/dynamic_loading/" + exampleNumber);

        waitForVisible(startButton);
    }

    public boolean isResultPresent() {

        return !driver.findElements(resultText).isEmpty();
    }

    public boolean isResultVisible() {

        return driver.findElements(resultText)
                .stream()
                .anyMatch(element -> element.isDisplayed());
    }

    public void startLoading() {

        click(startButton);
    }

    public String waitForResult() {

        return getText(resultText);
    }

    public boolean isLoadingCompleted() {

        return waitForInvisible(loadingIndicator);
    }
}