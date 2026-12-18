package tr.edu.sakarya.bil002.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class DataTablesPage extends BasePage {

    private final By rows =
            By.cssSelector("#table1 tbody tr");

    private final By lastNameHeader =
            By.cssSelector("#table1 thead th:nth-child(1)");

    private final By lastNameCells =
            By.cssSelector("#table1 tbody tr td:nth-child(1)");

    public DataTablesPage(WebDriver driver) {
        super(driver);
    }

    public void open() {

        openPage("/tables");

        waitForVisible(rows);
    }

    private WebElement findRowByEmail(String email) {

        return wait.until(webDriver ->
                webDriver.findElements(rows)
                        .stream()
                        .filter(row -> row.findElements(By.tagName("td"))
                                .get(2).getText().equals(email))
                        .findFirst()
                        .orElse(null)
        );
    }

    public String getCustomerLastName(String email) {

        return findRowByEmail(email)
                .findElements(By.tagName("td"))
                .get(0)
                .getText();
    }

    public String getCustomerFirstName(String email) {

        return findRowByEmail(email)
                .findElements(By.tagName("td"))
                .get(1)
                .getText();
    }

    public String getCustomerDue(String email) {

        return findRowByEmail(email)
                .findElements(By.tagName("td"))
                .get(3)
                .getText();
    }

    public List<String> getLastNames() {

        return driver.findElements(lastNameCells)
                .stream()
                .map(WebElement::getText)
                .toList();
    }

    public void sortByLastName() {

        click(lastNameHeader);
    }

    public List<String> waitForLastNameOrder(
            List<String> expectedOrder) {

        return wait.until(webDriver -> {

            List<String> actualOrder = getLastNames();

            return actualOrder.equals(expectedOrder)
                    ? actualOrder
                    : null;
        });
    }
}