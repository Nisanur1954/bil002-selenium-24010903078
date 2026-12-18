package tr.edu.sakarya.bil002.stepdefs;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;

import tr.edu.sakarya.bil002.driver.DriverFactory;
import tr.edu.sakarya.bil002.pages.DynamicControlsPage;

import static org.junit.jupiter.api.Assertions.*;

public class DynamicControlsSteps {

    private DynamicControlsPage dynamicControlsPage;

    @Given("kullanıcı dinamik kontroller sayfasındadır")
    public void dinamikKontrollerSayfasiniAc() {

        dynamicControlsPage = new DynamicControlsPage(
                DriverFactory.getDriver()
        );

        dynamicControlsPage.open();
    }

    @When("kullanıcı checkbox elemanını kaldırırsa")
    public void checkboxKaldir() {

        dynamicControlsPage.removeCheckbox();
    }

    @Then("checkbox elemanı sayfadan kaldırılmalıdır")
    public void checkboxKaldirildiMi() {

        assertTrue(
                dynamicControlsPage.isCheckboxRemoved(),
                "Checkbox elemani kaldirilmadi."
        );
    }

    @And("{string} checkbox durum mesajı görüntülenmelidir")
    public void checkboxMesajiniDogrula(String expected) {

        assertEquals(
                expected,
                dynamicControlsPage.getCheckboxMessage(),
                "Checkbox durum mesaji hatali."
        );
    }

    @Given("kullanıcı checkbox elemanını kaldırmıştır")
    public void checkboxKaldirilmis() {

        dynamicControlsPage.removeCheckbox();

        assertTrue(
                dynamicControlsPage.isCheckboxRemoved()
        );
    }

    @When("kullanıcı checkbox elemanını yeniden eklerse")
    public void checkboxEkle() {

        dynamicControlsPage.addCheckbox();
    }

    @Then("checkbox elemanı sayfada görünmelidir")
    public void checkboxGorunuyorMu() {

        assertTrue(
                dynamicControlsPage.isCheckboxPresent(),
                "Checkbox elemani yeniden eklenmedi."
        );
    }

    @Given("metin alanı devre dışıdır")
    public void metinAlaniBaslangictaDevreDisi() {

        assertTrue(
                dynamicControlsPage.isInputDisabled(),
                "Metin alani baslangicta devre disi degil."
        );
    }

    @When("kullanıcı metin alanını etkinleştirirse")
    public void metinAlaniniEtkinlestir() {

        dynamicControlsPage.enableInput();
    }

    @Then("metin alanı etkin olmalıdır")
    public void metinAlaniEtkinMi() {

        assertTrue(
                dynamicControlsPage.isInputEnabled(),
                "Metin alani etkinlestirilmedi."
        );
    }

    @And("{string} metin alanı durum mesajı görüntülenmelidir")
    public void metinAlaniMesajiniDogrula(String expected) {

        assertEquals(
                expected,
                dynamicControlsPage.getInputMessage(),
                "Metin alani durum mesaji hatali."
        );
    }

    @When("kullanıcı metin alanına {string} yazarsa")
    public void metinAlaninaYaz(String text) {

        dynamicControlsPage.enterText(text);
    }

    @Then("metin alanının değeri {string} olmalıdır")
    public void metinDegeriniDogrula(String expected) {

        assertEquals(
                expected,
                dynamicControlsPage.getInputValue(),
                "Girilen metin beklenen degerle eslesmedi."
        );
    }

    @Given("kullanıcı metin alanını etkinleştirmiştir")
    public void metinAlaniEtkinlestirilmis() {

        dynamicControlsPage.enableInput();

        assertTrue(
                dynamicControlsPage.isInputEnabled()
        );
    }

    @When("kullanıcı metin alanını devre dışı bırakırsa")
    public void metinAlaniniDevreDisiBirak() {

        dynamicControlsPage.disableInput();
    }

    @Then("metin alanı devre dışı olmalıdır")
    public void metinAlaniDevreDisiMi() {

        assertTrue(
                dynamicControlsPage.isInputDisabled(),
                "Metin alani devre disi birakilmadi."
        );
    }
}