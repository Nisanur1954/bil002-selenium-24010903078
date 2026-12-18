package tr.edu.sakarya.bil002.stepdefs;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;

import tr.edu.sakarya.bil002.driver.DriverFactory;
import tr.edu.sakarya.bil002.pages.LoginPage;
import tr.edu.sakarya.bil002.pages.SecurePage;

import static org.junit.jupiter.api.Assertions.*;

public class LoginSteps {

    private LoginPage loginPage;
    private SecurePage securePage;

    private void initializePages() {

        loginPage = new LoginPage(
                DriverFactory.getDriver()
        );

        securePage = new SecurePage(
                DriverFactory.getDriver()
        );
    }

    @Given("kullanıcı giriş sayfasındadır")
    public void kullaniciGirisSayfasinda() {

        initializePages();
        loginPage.open();
    }

    @When("kullanıcı {string} kullanıcı adı ve {string} şifresi ile giriş yaparsa")
    public void kullaniciGirisYapar(
            String username,
            String password
    ) {

        loginPage.login(username, password);
    }

    @Then("kullanıcı güvenli sayfaya yönlendirilmelidir")
    public void guvenliSayfaKontrolu() {

        assertTrue(
                securePage.isSecurePage(),
                "Kullanıcı güvenli sayfaya yönlendirilmedi."
        );

        assertEquals(
                "Secure Area",
                securePage.getHeading()
        );
    }

    @Then("kullanıcı giriş sayfasında kalmalıdır")
    public void girisSayfasiKontrolu() {

        assertTrue(
                loginPage.isLoginPage(),
                "Kullanıcı giriş sayfasında değil."
        );
    }

    @And("{string} başarı mesajını görmelidir")
    public void basariMesajiKontrolu(String expected) {

        String actual;

        if (loginPage.getCurrentUrl().contains("/secure")) {

            actual = securePage.getFlashMessage();

        } else {

            actual = loginPage.getFlashMessage();
        }

        assertEquals(
                expected,
                actual,
                "Başarı mesajı beklenen değerle eşleşmedi."
        );
    }

    @And("{string} hata mesajını görmelidir")
    public void hataMesajiKontrolu(String expected) {

        assertEquals(
                expected,
                loginPage.getFlashMessage(),
                "Hata mesajı beklenen değerle eşleşmedi."
        );
    }

    @When("kullanıcı oturumunu kapatırsa")
    public void oturumKapatma() {

        securePage.logout();
    }

    @Given("kullanıcı oturum açmamıştır")
    public void oturumAcilmamis() {

        initializePages();
    }

    @When("kullanıcı doğrudan güvenli sayfaya erişirse")
    public void dogrudanGuvenliSayfa() {

        securePage.open();
    }
}