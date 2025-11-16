package steps;

import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.ContactPage;

public class ContactSteps {

    private WebDriver driver;
    private ContactPage contact;

    @Given("Utilizatorul este pe pagina principală - Contact")
    public void openContactPage() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        contact = new ContactPage(driver);
        contact.open();
    }

    @When("Utilizatorul completeaza formularul de Contact")
    public void completeForm() {
        contact.setName("Test User");
        contact.setEmail("test@test.com");
        contact.setSubject("Subiect Test");
        contact.setMessage("Mesaj de test pentru verificare.");
    }

    @When("Utilizatorul trimite formularul de Contact")
    public void submitContact() {
        contact.submitForm();
    }

    @Then("Pagina nu se modifică, formularul este trimis")
    public void verifyURL() {

        String expected = "https://loving-hermann-e2094b.netlify.app/contact.html";
        String actual   = driver.getCurrentUrl();

        Assert.assertEquals(
                "URL modificat după submit! Actual: " + actual,
                expected,
                actual
        );

        driver.quit();
    }

}
