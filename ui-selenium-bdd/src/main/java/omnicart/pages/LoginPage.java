package omnicart.pages;
import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
public class LoginPage {
 private final WebDriver driver; private final WebDriverWait wait;
 public LoginPage(WebDriver driver) { this.driver=driver; this.wait=new WebDriverWait(driver, Duration.ofSeconds(10)); }
 public LoginPage open() { driver.get("https://www.saucedemo.com/"); return this; }
 public LoginPage enterUsername(String value) { wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name"))).clear(); driver.findElement(By.id("user-name")).sendKeys(value); return this; }
 public LoginPage enterPassword(String value) { driver.findElement(By.id("password")).clear(); driver.findElement(By.id("password")).sendKeys(value); return this; }
 public void submit() { wait.until(ExpectedConditions.elementToBeClickable(By.id("login-button"))).click(); }
 public String error() { return wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='error']"))).getText(); }
}
