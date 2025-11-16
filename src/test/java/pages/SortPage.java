package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class SortPage {

    private WebDriver driver;

    public SortPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openMensPage() {
        driver.get("https://loving-hermann-e2094b.netlify.app/mens");
    }

    public void selectSortOption(int value) {
        WebElement dropdown = driver.findElement(By.id("country1"));
        dropdown.click();

        WebElement option = driver.findElement(
                By.xpath("//select[@id='country1']/option[@value='" + value + "']"));
        option.click();

        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.presenceOfElementLocated(
                        By.cssSelector(".product-men[style*='order']")));
    }

    // ---------------------------------------------
    // SORTARE ELEMENTE DUPĂ CSS "order"
    // ---------------------------------------------
    private List<WebElement> getAllProducts() {
        List<WebElement> products = driver.findElements(By.cssSelector(".product-men"));

        products.sort((p1, p2) -> {
            int o1 = getOrderValue(p1);
            int o2 = getOrderValue(p2);
            return Integer.compare(o1, o2);
        });

        return products;
    }

    private int getOrderValue(WebElement el) {
        String style = el.getAttribute("style");  // ex: "order: 2;"
        if (style != null && style.contains("order")) {
            return Integer.parseInt(style.replaceAll("[^0-9]", ""));
        }
        return 0;
    }

    // ---------------------------------------------
    // DEBUG + GETTERS
    // ---------------------------------------------
    public String getFirstName() {
        WebElement first = getAllProducts().get(0);
        String name = first.findElement(By.cssSelector("h4 a")).getText().trim();
        int order = getOrderValue(first);

        System.out.println("=== DEBUG SORT ===");
        System.out.println("Primul produs (după sortarea CSS):");
        System.out.println("Nume produs: " + name);
        System.out.println("CSS order: " + order);
        System.out.println("Element HTML: " + first.getAttribute("outerHTML"));
        System.out.println("==================");

        return name;
    }

    public double getFirstPrice() {
        WebElement first = getAllProducts().get(0);
        String priceText = first
                .findElement(By.cssSelector(".item_price"))
                .getText()
                .replace("$", "")
                .trim();
        double price = Double.parseDouble(priceText);
        int order = getOrderValue(first);

        System.out.println("=== DEBUG SORT ===");
        System.out.println("Primul produs (după sortarea CSS):");
        System.out.println("Preț produs: " + price);
        System.out.println("CSS order: " + order);
        System.out.println("Element HTML: " + first.getAttribute("outerHTML"));
        System.out.println("==================");

        return price;
    }
}
