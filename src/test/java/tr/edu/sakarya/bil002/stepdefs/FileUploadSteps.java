package tr.edu.sakarya.bil002.stepdefs;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;

import tr.edu.sakarya.bil002.driver.DriverFactory;
import tr.edu.sakarya.bil002.pages.FileUploadPage;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class FileUploadSteps {

    private FileUploadPage fileUploadPage;

    @Given("kullanıcı dosya yükleme sayfasındadır")
    public void dosyaYuklemeSayfasiniAc() {

        fileUploadPage = new FileUploadPage(
                DriverFactory.getDriver()
        );

        fileUploadPage.open();
    }

    @When("kullanıcı {string} dosyasını seçerse")
    public void dosyaSec(String fileName) {

        Path filePath = Path.of(
                "src",
                "test",
                "resources",
                "testdata",
                fileName
        );

        fileUploadPage.selectFile(filePath);
    }

    @And("kullanıcı dosya yükleme işlemini başlatırsa")
    public void dosyaYukle() {

        fileUploadPage.upload();
    }

    @Then("dosya başarıyla yüklenmelidir")
    public void dosyaYuklendiMi() {

        assertTrue(
                fileUploadPage.isUploadSuccessful(),
                "Dosya basariyla yuklenmedi."
        );
    }

    @And("yüklenen dosyanın adı {string} olmalıdır")
    public void dosyaAdiniDogrula(String expected) {

        assertEquals(
                expected,
                fileUploadPage.getUploadedFileName(),
                "Yuklenen dosyanin adi hatali."
        );
    }

    @When("kullanıcı dosya seçmeden yükleme yaparsa")
    public void dosyasizYukleme() {

        fileUploadPage.uploadWithoutFile();
    }

    @Then("başarılı dosya yükleme gerçekleşmemelidir")
    public void dosyasizYuklemeReddedilmeli() {

        assertTrue(
                fileUploadPage.isUploadRejected(),
                "Dosya secilmeden basarili yukleme gerceklesti."
        );
    }
}