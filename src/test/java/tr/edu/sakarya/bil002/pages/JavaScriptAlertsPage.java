package tr.edu.sakarya.bil002.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class JavaScriptAlertsPage extends BasePage {

    private final By alertButton =
            By.xpath("//button[normalize-space()='Click for JS Alert']");

    private final By confirmButton =
            By.xpath("//button[normalize-space()='Click for JS Confirm']");

    private final By promptButton =
            By.xpath("//button[normalize-space()='Click for JS Prompt']");

    private final By result = By.id("result");

    public JavaScriptAlertsPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        openPage("/javascript_alerts");
        waitForVisible(alertButton);
    }

    public void openAlert() {
        click(alertButton);
    }

    public void openConfirm() {
        click(confirmButton);
    }

    public void openPrompt() {
        click(promptButton);
    }

    private Alert waitForAlert() {
        return wait.until(
                ExpectedConditions.alertIsPresent()
        );
    }

    public String getAlertText() {
        return waitForAlert().getText();
    }

    public void acceptAlert() {
        waitForAlert().accept();
    }

    public void dismissAlert() {
        waitForAlert().dismiss();
    }

    public void enterPromptText(String text) {
        Alert alert = waitForAlert();
        alert.sendKeys(text);
        alert.accept();
    }

    public String getResult(String expected) {

        wait.until(
                ExpectedConditions.textToBePresentInElementLocated(
                        result, expected
                )
        );

        return getText(result);
    }
}