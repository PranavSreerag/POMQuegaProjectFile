package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class HomePage {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    By gamesBtn = By.xpath("//button[contains(@aria-label,'Games')]");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(25));
        this.js = (JavascriptExecutor) driver;
    }

    public void openGamesTab() {
        WebElement games = wait.until(ExpectedConditions.presenceOfElementLocated(gamesBtn));
        js.executeScript("arguments[0].click();", games);
        System.out.println("✅ Games tab opened");
    }
}