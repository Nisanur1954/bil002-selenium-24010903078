package tr.edu.sakarya.bil002.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Keys;

public class SecurePage extends BasePage {

    private final By pageHeading = By.cssSelector("h2");

    private final By flashMessage = By.id("flash");

    private final By logoutButton =
            By.cssSelector("a[href='/logout']");

    public SecurePage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        openPage("/secure");
    }

    public String getHeading() {
        return getText(pageHeading);
    }

    public String getFlashMessage() {

        return getText(flashMessage)
                .replace("\u00D7", "")
                .strip();
    }

    public boolean isSecurePage() {

        waitForUrlContains("/secure");
        waitForVisible(logoutButton);

        return true;
    }

    public void logout() {

        waitForClickable(logoutButton)
                .sendKeys(Keys.ENTER);
}