
package omnicart.tests;

import java.time.Duration;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import omnicart.support.DriverFactory;
import omnicart.pages.LoginPage;
import omnicart.pages.InventoryPage;

public class CheckoutFlowTest {

 private WebDriver driver;
 private WebDriverWait wait;

 @BeforeMethod
 public void start() {
  driver = DriverFactory.getDriver();
  wait = new WebDriverWait(driver, Duration.ofSeconds(20));
  driver.get("https://www.saucedemo.com/");
 }

 @Test(groups = {"smoke", "regression"})
 public void addTwoProductsAndVerifyCheckoutMath() {

  LoginPage login = new LoginPage(driver);

  login.enterUsername("standard_user");
  login.enterPassword("secret_sauce");
  login.submit();

  wait.until(
          ExpectedConditions.urlContains("inventory.html")
  );

  wait.until(
          ExpectedConditions.visibilityOfElementLocated(
                  By.className("inventory_item")
          )
  );

  InventoryPage inventory = new InventoryPage(driver);

  inventory.sortLowToHigh();

  inventory.addProduct("Sauce Labs Onesie");
  inventory.addProduct("Sauce Labs Bike Light");

  Assert.assertEquals(
          inventory.cartCount(),
          2,
          "Two products should be added to the cart"
  );

  wait.until(
          ExpectedConditions.elementToBeClickable(
                  By.className("shopping_cart_link")
          )
  ).click();

  wait.until(
          ExpectedConditions.elementToBeClickable(
                  By.id("checkout")
          )
  ).click();

  wait.until(
          ExpectedConditions.visibilityOfElementLocated(
                  By.id("first-name")
          )
  );

  driver.findElement(By.id("first-name")).sendKeys("Test");
  driver.findElement(By.id("last-name")).sendKeys("User");
  driver.findElement(By.id("postal-code")).sendKeys("12345");

  driver.findElement(By.id("continue")).click();

  wait.until(d ->
          d.getCurrentUrl().contains("checkout-step-two.html")
                  || !d.findElements(By.cssSelector("[data-test='error']")).isEmpty()
  );

  if (!driver.findElements(By.cssSelector("[data-test='error']")).isEmpty()) {
   String errorMessage = driver.findElement(
           By.cssSelector("[data-test='error']")
   ).getText();

   Assert.fail("Checkout information error: " + errorMessage);
  }

  wait.until(
          ExpectedConditions.visibilityOfElementLocated(
                  By.className("summary_total_label")
          )
  );

  double subtotal = Double.parseDouble(
          driver.findElement(By.className("summary_subtotal_label"))
                  .getText()
                  .replace("Item total: $", "")
  );

  double tax = Double.parseDouble(
          driver.findElement(By.className("summary_tax_label"))
                  .getText()
                  .replace("Tax: $", "")
  );

  double total = Double.parseDouble(
          driver.findElement(By.className("summary_total_label"))
                  .getText()
                  .replace("Total: $", "")
  );

  Assert.assertEquals(
          subtotal + tax,
          total,
          0.011,
          "Subtotal plus tax should equal the total"
  );
 }

 @AfterMethod(alwaysRun = true)
 public void stop() {
  //DriverFactory.quit();
 }
}
