
package omnicart.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class InventoryPage {

 private final WebDriver driver;
 private final WebDriverWait wait;

 public InventoryPage(WebDriver driver) {
  this.driver = driver;
  this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
 }

 public void sortLowToHigh() {

  WebElement dropdown = wait.until(
          ExpectedConditions.elementToBeClickable(
                  By.className("product_sort_container")
          )
  );

  new Select(dropdown).selectByValue("lohi");

  wait.until(
          ExpectedConditions.visibilityOfAllElementsLocatedBy(
                  By.className("inventory_item")
          )
  );
 }

 public void addProduct(String productName) {

  By productCard = By.xpath(
          "//div[contains(@class,'inventory_item')]" +
                  "[.//div[contains(@class,'inventory_item_name') " +
                  "and normalize-space()=" + xpathLiteral(productName) + "]]"
  );

  By addButton = By.cssSelector("button.btn_inventory");

  WebElement card = wait.until(
          ExpectedConditions.visibilityOfElementLocated(productCard)
  );

  WebElement button = wait.until(
          ExpectedConditions.elementToBeClickable(
                  card.findElement(addButton)
          )
  );

  int expectedCount = cartCount() + 1;

  System.out.println("Product: " + productName);
  System.out.println("Button before click: " + button.getText());

  if (!button.getText().trim().equalsIgnoreCase("Add to cart")) {
   throw new IllegalStateException(
           "Cannot add product: " + productName +
                   ". Current button text: " + button.getText()
   );
  }

  button.click();

  wait.until(driver -> {
   WebElement currentCard = driver.findElement(productCard);
   WebElement currentButton = currentCard.findElement(addButton);

   return currentButton.getText().trim()
           .equalsIgnoreCase("Remove");
  });

  wait.until(driver -> cartCount() == expectedCount);

  System.out.println("Button after click: Remove");
  System.out.println("Cart count: " + cartCount());
 }

 public int cartCount() {

  List<WebElement> badges = driver.findElements(
          By.className("shopping_cart_badge")
  );

  if (badges.isEmpty()) {
   return 0;
  }

  return Integer.parseInt(
          badges.get(0).getText().trim()
  );
 }

 public void openCart() {

  wait.until(
          ExpectedConditions.elementToBeClickable(
                  By.className("shopping_cart_link")
          )
  ).click();
 }

 public List<WebElement> getProducts() {

  return wait.until(
          ExpectedConditions.visibilityOfAllElementsLocatedBy(
                  By.className("inventory_item")
          )
  );
 }

 private String xpathLiteral(String value) {

  if (!value.contains("'")) {
   return "'" + value + "'";
  }

  if (!value.contains("\"")) {
   return "\"" + value + "\"";
  }

  String[] parts = value.split("'");
  StringBuilder result = new StringBuilder("concat(");

  for (int i = 0; i < parts.length; i++) {

   if (i > 0) {
    result.append(", \"'\", ");
   }

   result.append("'").append(parts[i]).append("'");
  }

  result.append(")");

  return result.toString();
 }
}
