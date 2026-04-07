package Pages;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class EscapeTrackPage {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;
    Actions act;

    By startBtn = By.cssSelector(".game-start-btn");
    By canvas = By.tagName("canvas");

    public EscapeTrackPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(25));
        this.js = (JavascriptExecutor) driver;
        this.act = new Actions(driver);
    }

    public void clickStart() {
        WebElement start = wait.until(ExpectedConditions.elementToBeClickable(startBtn));
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", start);
        js.executeScript("arguments[0].click();", start);
        System.out.println("▶️ Escape Track Start clicked");
    }

    public void focusCanvas() {
        WebElement gameCanvas = wait.until(ExpectedConditions.presenceOfElementLocated(canvas));
        act.moveToElement(gameCanvas).click().perform();
        System.out.println("🎮 Escape Track canvas focused");
    }
}