package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ContactPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By contactForm      = By.cssSelector("div.contact-form form");
    private By inputName        = By.cssSelector("div.contact-form form input[name='Name']");
    private By inputEmail       = By.cssSelector("div.contact-form form input[name='Email']");
    private By inputSubject     = By.cssSelector("div.contact-form form input[name='Subject']");
    private By textareaMessage  = By.cssSelector("div.contact-form form textarea[name='Message']");
    private By sendButton       = By.cssSelector("div.contact-form form input[type='submit'][value='SEND']");

    public ContactPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void open() {
        driver.get("https://loving-hermann-e2094b.netlify.app/contact.html");

        WebElement form = wait.until(ExpectedConditions.presenceOfElementLocated(contactForm));

        // Scroll până la formular
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", form);

        sleep(500);
    }

    private void write(By locator, String value) {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(locator));

        el.click();
        el.clear();
        el.sendKeys(value);

        sleep(200);
    }

    public void setName(String name) {
        write(inputName, name);
    }

    public void setEmail(String email) {
        write(inputEmail, email);
    }

    public void setSubject(String subject) {
        write(inputSubject, subject);
    }

    public void setMessage(String message) {
        write(textareaMessage, message);
    }

    public void submitForm() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(sendButton));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", btn);

        sleep(200);
        btn.click();
        sleep(800);
    }

    private void sleep(long ms) {
        try { Thread.sleep(ms); } catch (Exception ignored) {}
    }
}
