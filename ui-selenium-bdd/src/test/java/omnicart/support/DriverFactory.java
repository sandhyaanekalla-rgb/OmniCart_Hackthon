package omnicart.support;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.nio.file.Files;
import java.nio.file.Path;
public final class DriverFactory {
 private static WebDriver driver;
 private DriverFactory() {}
 public static WebDriver getDriver() {
  if (driver == null) {
   String configured = System.getProperty("webdriver.chrome.driver", "C:\\WebDriver\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
   if (Files.isRegularFile(Path.of(configured))) System.setProperty("webdriver.chrome.driver", configured);
   ChromeOptions options = new ChromeOptions();
   options.addArguments("--start-maximized");
   driver = new ChromeDriver(options);
  }
  return driver;
 }
 public static void quit() { if (driver != null) { driver.quit(); driver = null; } }
}
