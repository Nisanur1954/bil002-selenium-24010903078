package tr.edu.sakarya.bil002.stepdefs;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import tr.edu.sakarya.bil002.driver.DriverFactory;
import tr.edu.sakarya.bil002.pages.DataTablesPage;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DataTablesSteps {

    private DataTablesPage tablesPage;

    @Given("kullanıcı veri tabloları sayfasındadır")
    public void tabloSayfasiniAc() {

        tablesPage = new DataTablesPage(
                DriverFactory.getDriver()
        );

        tablesPage.open();
    }

    @Then("{string} e-posta adresli müşterinin adı {string} olmalıdır")
    public void musteriAdiniDogrula(
            String email, String expected) {

        assertEquals(
                expected,
                tablesPage.getCustomerFirstName(email),
                "Musteri adi hatali."
        );
    }

    @Then("{string} e-posta adresli müşterinin soyadı {string} olmalıdır")
    public void musteriSoyadiniDogrula(
            String email, String expected) {

        assertEquals(
                expected,
                tablesPage.getCustomerLastName(email),
                "Musteri soyadi hatali."
        );
    }

    @Then("{string} e-posta adresli müşterinin borç tutarı {string} olmalıdır")
    public void musteriBorcunuDogrula(
            String email, String expected) {

        assertEquals(
                expected,
                tablesPage.getCustomerDue(email),
                "Musteri borc tutari hatali."
        );
    }

    @When("kullanıcı soyadı sütununa tıklarsa")
    public void soyadinaGoreSirala() {

        tablesPage.sortByLastName();
    }

    @Then("müşteriler artan alfabetik sırada görüntülenmelidir")
    public void artanSiralamayiDogrula() {

        List<String> expected = List.of(
                "Bach", "Conway", "Doe", "Smith"
        );

        assertEquals(
                expected,
                tablesPage.waitForLastNameOrder(expected),
                "Artan siralama hatali."
        );
    }

    @When("kullanıcı soyadı sütununa tekrar tıklarsa")
    public void tersSirala() {

        tablesPage.sortByLastName();
    }

    @Then("müşteriler azalan alfabetik sırada görüntülenmelidir")
    public void azalanSiralamayiDogrula() {

        List<String> expected = List.of(
                "Smith", "Doe", "Conway", "Bach"
        );

        assertEquals(
                expected,
                tablesPage.waitForLastNameOrder(expected),
                "Azalan siralama hatali."
        );
    }
}