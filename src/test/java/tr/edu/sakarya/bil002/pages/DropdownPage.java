package tr.edu.sakarya.bil002.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownPage extends BasePage {

    private final By dropdown = By.id("dropdown");

    public DropdownPage(WebDriver driver) {
        super(driver);
    }

    public void open() {

        openPage("/dropdown");

        waitForVisible(dropdown);
    }

    public void selectOption(String optionText) {

        Select select = new Select(
                waitForClickable(dropdown)
        );

        select.selectByVisibleText(optionText);
    }

    public String getSelectedOption() {

        Select select = new Select(
                waitForVisible(dropdown)
        );

        return select.getFirstSelectedOption().getText();
    }

    public String getSelectedValue() {

        Select select = new Select(
                waitForVisible(dropdown)
        );

        return select.getFirstSelectedOption()
                .getDomProperty("value");
    }
}