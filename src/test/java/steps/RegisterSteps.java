package steps;

import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.ContactPage;
import pages.RegisterPage;

public class RegisterSteps {

    private WebDriver driver;
    private ContactPage contactPage;
    private RegisterPage registerPage;

    @Given("Utilizatorul este pe pagina principală - Register")
    public void openPage() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        contactPage = new ContactPage(driver);
        contactPage.open();

        registerPage = new RegisterPage(driver);
    }

    @When("Utilizatorul deschide fereastra Sign Up")
    public void openModal() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");
        registerPage.openModal();
    }

    @When("Utilizatorul completează formularul de Sign Up cu date valide")
    public void fillForm() {
        registerPage.setName("Test User");
        registerPage.setEmail("test@test.com");
        registerPage.setPassword("123456");
        registerPage.setConfirmPassword("123456");
    }

    @When("Utilizatorul apasă butonul Sign Up")
    public void submitSignup() {
        registerPage.submit();
    }

    @Then("Pagina rămâne aceeași, înregistrarea este efectuată")
    public void verifyURL() {

        try { Thread.sleep(700); } catch (Exception ignored) {}

        String expected = "https://loving-hermann-e2094b.netlify.app/contact.html";
        String actual = driver.getCurrentUrl();

        System.out.println("DEBUG URL Final = " + actual);

        Assert.assertEquals(
                "URL greșit după SignUp! A primit: " + actual,
                expected,
                actual
        );

        driver.quit();
    }

}
