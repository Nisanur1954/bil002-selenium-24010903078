package tr.edu.sakarya.bil002.stepdefs;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import tr.edu.sakarya.bil002.driver.DriverFactory;
import tr.edu.sakarya.bil002.pages.JavaScriptAlertsPage;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class JavaScriptAlertsSteps {

    private JavaScriptAlertsPage alertsPage;

    @Given("kullanıcı JavaScript uyarıları sayfasındadır")
    public void uyariSayfasiniAc() {

        alertsPage = new JavaScriptAlertsPage(
                DriverFactory.getDriver()
        );

        alertsPage.open();
    }

    @When("kullanıcı Alert penceresini açarsa")
    public void alertAc() {
        alertsPage.openAlert();
    }

    @When("kullanıcı Confirm penceresini açarsa")
    public void confirmAc() {
        alertsPage.openConfirm();
    }

    @When("kullanıcı Prompt penceresini açarsa")
    public void promptAc() {
        alertsPage.openPrompt();
    }

    @Then("uyarı metni {string} olmalıdır")
    public void uyariMetniniDogrula(String expected) {

        assertEquals(
                expected,
                alertsPage.getAlertText(),
                "Uyari metni beklenen degerle eslesmedi."
        );
    }

    @When("kullanıcı uyarıyı onaylarsa")
    public void uyariyiOnayla() {
        alertsPage.acceptAlert();
    }

    @When("kullanıcı uyarıyı iptal ederse")
    public void uyariyiIptalEt() {
        alertsPage.dismissAlert();
    }

    @When("kullanıcı Prompt penceresine {string} yazıp onaylarsa")
    public void promptMetniniGir(String text) {
        alertsPage.enterPromptText(text);
    }

    @Then("JavaScript işlem sonucu {string} olmalıdır")
    public void islemSonucunuDogrula(String expected) {

        assertEquals(
                expected,
                alertsPage.getResult(expected),
                "JavaScript islem sonucu hatali."
        );
    }
}