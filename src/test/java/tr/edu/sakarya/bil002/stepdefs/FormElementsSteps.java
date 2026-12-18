package tr.edu.sakarya.bil002.stepdefs;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;

import tr.edu.sakarya.bil002.driver.DriverFactory;
import tr.edu.sakarya.bil002.pages.CheckboxPage;
import tr.edu.sakarya.bil002.pages.DropdownPage;

import static org.junit.jupiter.api.Assertions.*;

public class FormElementsSteps {

    private CheckboxPage checkboxPage;
    private DropdownPage dropdownPage;

    @Given("kullanıcı checkbox sayfasındadır")
    public void checkboxSayfasiniAc() {

        checkboxPage = new CheckboxPage(
                DriverFactory.getDriver()
        );

        checkboxPage.open();
    }

    @Then("{int} numaralı checkbox seçili olmamalıdır")
    public void checkboxSeciliOlmamali(int number) {

        assertFalse(
                checkboxPage.isSelected(number),
                "Checkbox secili olmamalidir."
        );
    }

    @Then("{int} numaralı checkbox seçili olmalıdır")
    public void checkboxSeciliOlmali(int number) {

        assertTrue(
                checkboxPage.isSelected(number),
                "Checkbox secili olmalidir."
        );
    }

    @When("kullanıcı {int} numaralı checkbox elemanını seçerse")
    public void checkboxSec(int number) {

        checkboxPage.setSelected(number, true);
    }

    @When("kullanıcı {int} numaralı checkbox elemanının seçimini kaldırırsa")
    public void checkboxSeciminiKaldir(int number) {

        checkboxPage.setSelected(number, false);
    }

    @Given("kullanıcı dropdown sayfasındadır")
    public void dropdownSayfasiniAc() {

        dropdownPage = new DropdownPage(
                DriverFactory.getDriver()
        );

        dropdownPage.open();
    }

    @When("kullanıcı açılır menüden {string} seçeneğini seçerse")
    public void dropdownSecenekSec(String option) {

        dropdownPage.selectOption(option);
    }

    @Then("seçili menü seçeneği {string} olmalıdır")
    public void seciliSecenegiDogrula(String expected) {

        assertEquals(
                expected,
                dropdownPage.getSelectedOption(),
                "Secilen menu secenegi hatali."
        );
    }

    @And("seçili menü değeri {string} olmalıdır")
    public void seciliDegeriDogrula(String expected) {

        assertEquals(
                expected,
                dropdownPage.getSelectedValue(),
                "Secilen menu degeri hatali."
        );
    }
}