package tr.edu.sakarya.bil002.stepdefs;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;

import tr.edu.sakarya.bil002.driver.DriverFactory;
import tr.edu.sakarya.bil002.pages.DynamicLoadingPage;

import static org.junit.jupiter.api.Assertions.*;

public class DynamicLoadingSteps {

    private DynamicLoadingPage dynamicLoadingPage;

    @Given("kullanıcı {int} numaralı dinamik yükleme sayfasındadır")
    public void dinamikYuklemeSayfasiniAc(int exampleNumber) {

        dynamicLoadingPage = new DynamicLoadingPage(
                DriverFactory.getDriver()
        );

        dynamicLoadingPage.openExample(exampleNumber);
    }

    @Then("sonuç elemanı sayfada bulunmalıdır")
    public void sonucElemaniBulunmali() {

        assertTrue(
                dynamicLoadingPage.isResultPresent(),
                "Sonuc elemani DOM icerisinde bulunamadi."
        );
    }

    @And("sonuç metni görünür olmamalıdır")
    public void sonucMetniGorunmemeli() {

        assertFalse(
                dynamicLoadingPage.isResultVisible(),
                "Sonuc metni baslangicta gorunur olmamalidir."
        );
    }

    @Then("sonuç elemanı sayfada bulunmamalıdır")
    public void sonucElemaniBulunmamali() {

        assertFalse(
                dynamicLoadingPage.isResultPresent(),
                "Sonuc elemani henuz olusturulmamaliydi."
        );
    }

    @When("kullanıcı içerik yüklemeyi başlatırsa")
    public void icerikYuklemeyiBaslat() {

        dynamicLoadingPage.startLoading();
    }

    @Then("{string} sonuç metni görüntülenmelidir")
    public void sonucMetniniDogrula(String expected) {

        assertEquals(
                expected,
                dynamicLoadingPage.waitForResult(),
                "Yuklenen sonuc metni beklenen degerle eslesmedi."
        );
    }

    @And("yükleme göstergesi kaybolmalıdır")
    public void yuklemeGostergesiKaybolmali() {

        assertTrue(
                dynamicLoadingPage.isLoadingCompleted(),
                "Yukleme gostergesi kaybolmadi."
        );
    }
}