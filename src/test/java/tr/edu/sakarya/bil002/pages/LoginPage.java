package tr.edu.sakarya.bil002.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By usernameInput = By.id("username");

    private final By passwordInput = By.id("password");

    private final By loginButton =
            By.cssSelector("button[type='submit']");

    private final By flashMessage = By.id("flash");

    private final By pageHeading = By.cssSelector("h2");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void open() {

        openPage("/login");

        waitForVisible(usernameInput);
    }

    public void login(String username, String password) {

        type(usernameInput, username);
        type(passwordInput, password);

        click(loginButton);

        waitForVisible(flashMessage);
    }

    public String getFlashMessage() {

        return getText(flashMessage)
                .replace("\u00D7", "")
                .strip();
    }

    public String getHeading() {
        return getText(pageHeading);
    }

    public boolean isLoginPage() {

        waitForUrlContains("/login");
        waitForVisible(usernameInput);

        return true;
    }
}