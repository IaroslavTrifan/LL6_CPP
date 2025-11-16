package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegisterPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By signUpButton = By.cssSelector("a[data-target='#myModal2']");

    private By modalRegister = By.cssSelector("#myModal2 .modal-content");

    private By inputName = By.cssSelector("#myModal2 form input[name='Name']");
    private By inputEmail = By.cssSelector("#myModal2 form input[name='Email']");
    private By inputPassword = By.cssSelector("#myModal2 form input[name='password']");
    private By inputConfirm = By.cssSelector("#myModal2 form input[name='Confirm Password']");

    private By submitButton = By.cssSelector("#myModal2 form input[type='submit'][value='Sign Up']");

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void openModal() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(signUpButton));

        btn.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(modalRegister));
    }

    private void write(By locator, String text) {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(locator));
        el.click();
        el.clear();
        el.sendKeys(text);
    }

    public void setName(String name) {
        write(inputName, name);
    }

    public void setEmail(String email) {
        write(inputEmail, email);
    }

    public void setPassword(String pass) {
        write(inputPassword, pass);
    }

    public void setConfirmPassword(String pass) {
        write(inputConfirm, pass);
    }

    public void submit() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(submitButton));
        btn.click();
    }
}
