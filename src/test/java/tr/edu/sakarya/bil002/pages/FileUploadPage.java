package tr.edu.sakarya.bil002.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.nio.file.Files;
import java.nio.file.Path;

public class FileUploadPage extends BasePage {

    private final By fileInput =
            By.id("file-upload");

    private final By uploadButton =
            By.id("file-submit");

    private final By uploadedFiles =
            By.id("uploaded-files");

    private final By successHeading =
            By.xpath("//h3[normalize-space()='File Uploaded!']");

    public FileUploadPage(WebDriver driver) {
        super(driver);
    }

    public void open() {

        openPage("/upload");

        waitForVisible(fileInput);
        waitForClickable(uploadButton);
    }

    public void selectFile(Path filePath) {

        Path absolutePath = filePath
                .toAbsolutePath()
                .normalize();

        if (!Files.isRegularFile(absolutePath)) {

            throw new IllegalArgumentException(
                    "Test dosyasi bulunamadi: " + absolutePath
            );
        }

        waitForVisible(fileInput)
                .sendKeys(absolutePath.toString());
    }

    public void upload() {

        click(uploadButton);
    }

    public boolean isUploadSuccessful() {

        return waitForVisible(successHeading)
                .isDisplayed();
    }

    public String getUploadedFileName() {

        return getText(uploadedFiles).strip();
    }

    public boolean isUploadRejected() {

        wait.until(
                ExpectedConditions.stalenessOf(
                        originalUploadButton
                )
        );

        return driver.findElements(successHeading)
                .stream()
                .noneMatch(element -> element.isDisplayed());
    }

    private org.openqa.selenium.WebElement originalUploadButton;

    public void uploadWithoutFile() {

        originalUploadButton =
                waitForClickable(uploadButton);

        originalUploadButton.click();
    }
}