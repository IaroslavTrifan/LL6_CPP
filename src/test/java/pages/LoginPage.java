package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By signInLink = By.cssSelector("a[data-target='#myModal']");

    // Conținutul modalului
    private By modal = By.cssSelector("#myModal .modal-content");

    private By inputName = By.cssSelector("#myModal input[name='Name']");
    private By inputEmail = By.cssSelector("#myModal input[name='Email']");

    private By btnSignIn = By.cssSelector("#myModal input[type='submit'][value='Sign In']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void openModal() {
        wait.until(ExpectedConditions.elementToBeClickable(signInLink)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(modal));
    }

    private void write(By locator, String value) {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(locator));
        el.click();
        el.clear();
        el.sendKeys(value);
    }

    public void setName(String name) {
        write(inputName, name);
    }

    public void setEmail(String email) {
        write(inputEmail, email);
    }

    public void submit() {
        wait.until(ExpectedConditions.elementToBeClickable(btnSignIn)).click();
    }
}
