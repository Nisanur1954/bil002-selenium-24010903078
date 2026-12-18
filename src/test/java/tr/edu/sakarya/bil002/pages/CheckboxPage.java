package tr.edu.sakarya.bil002.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CheckboxPage extends BasePage {

    private final By firstCheckbox =
            By.cssSelector("#checkboxes input:nth-of-type(1)");

    private final By secondCheckbox =
            By.cssSelector("#checkboxes input:nth-of-type(2)");

    public CheckboxPage(WebDriver driver) {
        super(driver);
    }

    public void open() {

        openPage("/checkboxes");

        waitForVisible(firstCheckbox);
        waitForVisible(secondCheckbox);
    }

    private By getCheckboxLocator(int number) {

        return switch (number) {

            case 1 -> firstCheckbox;

            case 2 -> secondCheckbox;

            default -> throw new IllegalArgumentException(
                    "Gecersiz checkbox numarasi: " + number
            );
        };
    }

    public boolean isSelected(int number) {

        return waitForVisible(
                getCheckboxLocator(number)
        ).isSelected();
    }

    public void setSelected(int number, boolean selected) {

        WebElement checkbox = waitForClickable(
                getCheckboxLocator(number)
        );

        if (checkbox.isSelected() != selected) {

            checkbox.click();
        }
    }
}