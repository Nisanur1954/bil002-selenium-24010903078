package tr.edu.sakarya.bil002.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DynamicControlsPage extends BasePage {

    private final By checkbox =
            By.cssSelector("#checkbox-example input[type='checkbox']");

    private final By checkboxButton =
            By.cssSelector("#checkbox-example button");

    private final By checkboxMessage =
            By.cssSelector("#checkbox-example #message");

    private final By textInput =
            By.cssSelector("#input-example input[type='text']");

    private final By inputButton =
            By.cssSelector("#input-example button");

    private final By inputMessage =
            By.cssSelector("#input-example #message");

    public DynamicControlsPage(WebDriver driver) {
        super(driver);
    }

    public void open() {

        openPage("/dynamic_controls");

        waitForVisible(checkboxButton);
        waitForVisible(inputButton);
    }

    public void removeCheckbox() {

        waitForVisible(checkbox);

        click(checkboxButton);
    }

    public void addCheckbox() {

        click(checkboxButton);
    }

    public boolean isCheckboxRemoved() {

        return wait.until(
                ExpectedConditions.numberOfElementsToBe(
                        checkbox, 0
                )
        ).isEmpty();
    }

    public boolean isCheckboxPresent() {

        return waitForVisible(checkbox).isDisplayed();
    }

    public String getCheckboxMessage() {

        return getText(checkboxMessage);
    }

    public void enableInput() {

        click(inputButton);
    }

    public void disableInput() {

        click(inputButton);
    }

    public boolean isInputEnabled() {

        return waitForClickable(textInput).isEnabled();
    }

    public boolean isInputDisabled() {

        return wait.until(
                webDriver ->
                        !webDriver.findElement(textInput).isEnabled()
        );
    }

    public String getInputMessage() {

        return getText(inputMessage);
    }

    public void enterText(String text) {

        waitForClickable(textInput);

        type(textInput, text);
    }

    public String getInputValue() {

        return waitForVisible(textInput)
                .getDomProperty("value");
    }
}