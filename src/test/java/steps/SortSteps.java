package steps;

import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import pages.SortPage;

public class SortSteps {

    private WebDriver driver = Hooks.driver;
    private SortPage sortPage = new SortPage(driver);

    @Given("Utilizatorul este pe pagina Men's")
    public void openMensPage() {
        sortPage.openMensPage();
    }

    @When("Utilizatorul selectează opțiunea de sortare Name A-Z")
    public void sortAZ() throws Exception {
        sortPage.selectSortOption(0);
        Thread.sleep(1500);
    }

    @Then("Primul produs începe cu litera A")
    public void verifyAZ() {
        String name = sortPage.getFirstName();
        Assert.assertTrue("Produsul nu începe cu A! A primit: " + name,
                name.startsWith("A"));
    }

    @When("Utilizatorul selectează opțiunea de sortare Name Z-A")
    public void sortZA() throws Exception {
        sortPage.selectSortOption(1);
        Thread.sleep(1500);
    }

    @Then("Primul produs începe cu litera R")
    public void verifyZA() {
        String name = sortPage.getFirstName();
        Assert.assertTrue("Produsul nu începe cu R! A primit: " + name,
                name.startsWith("R"));
    }

    @When("Utilizatorul selectează opțiunea de sortare Price High-Low")
    public void sortHighLow() throws Exception {
        sortPage.selectSortOption(2);
        Thread.sleep(1500);
    }

    @Then("Primul produs are prețul 260.99")
    public void verifyHighLow() {
        double price = sortPage.getFirstPrice();
        Assert.assertEquals(260.99, price, 0.01);
    }

    @When("Utilizatorul selectează opțiunea de sortare Price Low-High")
    public void sortLowHigh() throws Exception {
        sortPage.selectSortOption(3);
        Thread.sleep(1500);
    }

    @Then("Primul produs are prețul 30.99")
    public void verifyLowHigh() {
        double price = sortPage.getFirstPrice();
        Assert.assertEquals(30.99, price, 0.01);
    }
}
