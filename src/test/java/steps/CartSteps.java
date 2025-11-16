package steps;

import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.CartPage;

public class CartSteps {

    private WebDriver driver;
    private CartPage cartPage;

    @Given("Utilizatorul este pe pagina de Women's")
    public void openWomensPage() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        cartPage = new CartPage(driver);
        cartPage.openPage();
    }

    @When("Utilizatorul derulează până la un produs și apasă Add to Cart")
    public void addProduct() {
        cartPage.scrollToProduct();
        cartPage.addToCart();
    }

    @Then("Butonul de ștergere din coș devine vizibil")
    public void verifyCartButton() {

        try { Thread.sleep(1200); } catch (Exception ignored) {}

        boolean visible = cartPage.isRemoveButtonVisible();

        Assert.assertTrue(
                "⚠️ Butonul de ștergere NU este vizibil → produsul NU a fost adăugat!",
                visible
        );

        System.out.println("✔ Produsul a fost adăugat cu succes, buton remove vizibil!");

        driver.quit();
    }
}
