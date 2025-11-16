package steps;

import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.ContactPage;
import pages.LoginPage;

public class LoginSteps {

    private WebDriver driver;
    private ContactPage contactPage;
    private LoginPage loginPage;

    @Given("Utilizatorul este pe pagina principală - Login")
    public void openContactPage() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        contactPage = new ContactPage(driver);
        contactPage.open();

        loginPage = new LoginPage(driver);
    }

    @When("Utilizatorul deschide fereastra modală Sign In")
    public void openLoginModal() {

        // Scroll sus ca să fie vizibil Sign In
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");

        loginPage.openModal();
    }

    @When("Utilizatorul completează formularul de autentificare")
    public void fillLoginForm() {
        loginPage.setName("Test User");
        loginPage.setEmail("test@test.com");
    }

    @When("Utilizatorul apasă butonul Sign In")
    public void submitLogin() {
        loginPage.submit();
    }

    @Then("Pagina rămâne neschimbată, autentificarea este efectuată")
    public void verifyURL() {

        String expected = "https://loving-hermann-e2094b.netlify.app/contact.html";
        String actual   = driver.getCurrentUrl();

        System.out.println("DEBUG URL Final = " + actual);

        Assert.assertEquals(
                "URL modificat după tentativa de login! Actual: " + actual,
                expected,
                actual
        );

        driver.quit();
    }
}
