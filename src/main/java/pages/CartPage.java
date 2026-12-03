package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.util.List;

public class CartPage {

    WebDriver driver;

        By cartItems =
                By.className("inventory_item_name");

        public CartPage(WebDriver driver) {
            this.driver = driver;
        }

        public List<String> getCartProductNames() {

            return driver.findElements(cartItems)
                    .stream()
                    .map(element -> element.getText())
                    .toList();
        }
    }

