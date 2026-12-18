package tr.edu.sakarya.bil002.stepdefs;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import tr.edu.sakarya.bil002.driver.DriverFactory;
import tr.edu.sakarya.bil002.pages.WindowsPage;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class WindowsSteps {

    private WindowsPage windowsPage;

    @Given("kullanıcı pencere yönetimi sayfasındadır")
    public void pencereSayfasiniAc() {

        windowsPage = new WindowsPage(
                DriverFactory.getDriver()
        );

        windowsPage.open();
    }

    @When("kullanıcı yeni pencere açarsa")
    public void yeniPencereAc() {

        windowsPage.openNewWindow();
    }

    @Then("açık pencere sayısı {int} olmalıdır")
    public void pencereSayisiniDogrula(int expected) {

        assertEquals(
                expected,
                windowsPage.getWindowCount(),
                "Acik pencere sayisi hatali."
        );
    }

    @When("kullanıcı yeni pencereye geçerse")
    public void yeniPencereyeGec() {

        windowsPage.switchToNewWindow();
    }

    @Then("pencere başlığı {string} olmalıdır")
    public void pencereBasliginiDogrula(String expected) {

        assertEquals(
                expected,
                windowsPage.getWindowHeading(),
                "Pencere basligi hatali."
        );
    }

    @Given("kullanıcı yeni pencere açmıştır")
    public void yeniPencereAcilmis() {

        windowsPage.openNewWindow();

        assertEquals(2, windowsPage.getWindowCount());
    }

    @Given("kullanıcı yeni pencereye geçmiştir")
    public void yeniPencereyeGecilmis() {

        windowsPage.switchToNewWindow();

        assertEquals(
                "New Window",
                windowsPage.getWindowHeading()
        );
    }

    @When("kullanıcı yeni pencereyi kapatıp ana pencereye dönerse")
    public void anaPencereyeDon() {

        windowsPage.closeNewWindowAndReturn();
    }
}