package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ProductsPage {

   WebDriver driver;
    WebDriverWait wait;

    // Locators  inventory_item
    private final By inventoryItems = By.cssSelector(".inventory_item");
    private final By itemName = By.cssSelector(".inventory_item_name");
    private final By addToCartButton = By.cssSelector("button[id^='add-to-cart']");
    private final By shoppingCartBadge = By.cssSelector(".shopping_cart_badge");
    private final By cartContainerLink = By.cssSelector(".shopping_cart_link");
    private final By removeItemLink = By.cssSelector("button[id^='remove']");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Finds a product card by matching its title, then clicks its "Add to cart" button.
     *
     * @param targetProductName Exact name of the product as displayed on the page.
     */
    public void addProductToCartByName(String targetProductName) {
        // Wait for product cards to be populated
        List<WebElement> products = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(inventoryItems)
        );

        WebElement matchedProductCard = products.stream()
                .filter(card -> card.findElement(itemName).getText().trim().equalsIgnoreCase(targetProductName))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Product not found in catalog: " + targetProductName));

        // Click the scoped "Add to cart" button inside that specific card
        matchedProductCard.findElement(addToCartButton).click();
    }

    public int getCartItemCount() {
        List<WebElement> badges = driver.findElements(shoppingCartBadge);
        if (badges.isEmpty()) {
            return 0;
        }
        return Integer.parseInt(badges.get(0).getText().trim());
    }

    public CartPage openCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartContainerLink)).click();
        return new CartPage(driver);
    }


    public void removeItemFromCart(String targetProductName) {

        List<WebElement> products = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(inventoryItems));
        WebElement matchedProductCard = products.stream()
                .filter(card -> card.findElement(itemName).getText().trim().equalsIgnoreCase(targetProductName))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Product not found in catalog: " + targetProductName));

        // Click the scoped "Remove" button inside that specific product card
        matchedProductCard.findElement(removeItemLink).click();

        ;

    }
}