package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class CartPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By productAddButton = By.xpath("(//input[@value='Add to cart'])[3]");
    private By removeButton = By.xpath("//button[@class='minicart-remove']");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void openPage() {
        driver.get("https://loving-hermann-e2094b.netlify.app/womens");
    }

    public void scrollToProduct() {
        WebElement element = driver.findElement(productAddButton);

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView(true);", element);

        try { Thread.sleep(700); } catch (Exception ignored) {}
    }

    public void addToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(productAddButton)).click();
    }

    public boolean isRemoveButtonVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(removeButton));
            return true;
        } catch(Exception e) {
            return false;
        }
    }
}
