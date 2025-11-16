package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ReviewPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By reviewsTab  = By.xpath("//li[@aria-controls='tab_item-1']");
    private By nameField   = By.xpath("//div[@class='add-review']//input[@name='Name']");
    private By emailField  = By.xpath("//div[@class='add-review']//input[@name='Email']");
    private By messageArea = By.xpath("//div[@class='add-review']//textarea[@name='Message']");
    private By sendButton  = By.xpath("//div[@class='add-review']//input[@value='SEND']");

    public ReviewPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void openSinglePage() {
        driver.get("https://loving-hermann-e2094b.netlify.app/single");
    }

    public void openReviewsTab() {
        driver.findElement(reviewsTab).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameField));
    }

    public void fillReviewForm() {
        driver.findElement(nameField).sendKeys("Test User");
        driver.findElement(emailField).sendKeys("test@mail.com");
        driver.findElement(messageArea).sendKeys("Acesta este un review automat.");
    }

    public void submitReview() {

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",
                driver.findElement(sendButton));

        wait.until(ExpectedConditions.elementToBeClickable(sendButton)).click();
    }
}
