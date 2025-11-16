package steps;

import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import pages.ReviewPage;

public class ReviewSteps {

    private WebDriver driver = Hooks.driver;
    private ReviewPage reviewPage = new ReviewPage(driver);

    @Given("Utilizatorul este pe pagina de Single Product")
    public void openSinglePage() {
        reviewPage.openSinglePage();
    }

    @When("Utilizatorul accesează secțiunea Reviews")
    public void openReviewsTab() {
        reviewPage.openReviewsTab();
    }

    @When("Utilizatorul completează formularul de Review")
    public void fillReview() {
        reviewPage.fillReviewForm();
    }

    @When("Utilizatorul trimite review-ul")
    public void submitReview() {
        reviewPage.submitReview();
    }

    @Then("Pagina rămâne aceeași \\(Single Product)")
    public void verifyURL() {

        try { Thread.sleep(700); } catch (Exception ignored) {}

        String expected = "https://loving-hermann-e2094b.netlify.app/single";
        String actual = driver.getCurrentUrl();

        System.out.println("DEBUG URL FINAL = " + actual);

        Assert.assertEquals(
                "URL greșit după Review! A primit: " + actual,
                expected,
                actual
        );
    }
}
