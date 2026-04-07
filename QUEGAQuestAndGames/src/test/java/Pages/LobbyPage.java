package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class LobbyPage {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    public LobbyPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(25));
        this.js = (JavascriptExecutor) driver;
    }

    public void openLobby() {
        driver.navigate().to("https://quega-staging.ashontech.in/lobby");
        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
    }

    public WebElement scrollToElement(By locator) {
        for (int i = 0; i < 15; i++) {
            try {
                WebElement el = driver.findElement(locator);
                if (el.isDisplayed()) {
                    return el;
                }
            } catch (Exception e) {}

            js.executeScript("window.scrollBy(0,400)");
            sleep(1000);
        }

        throw new RuntimeException("❌ Element not found after scrolling: " + locator);
    }

    public void openGame(String gameName) {
        System.out.println("🔍 Trying to open game: " + gameName);

        WebElement gameCard;

        if (gameName.equalsIgnoreCase("DigiX")) {
            // Special locator for DigiX
            gameCard = scrollToElement(By.xpath(
                "//div[contains(@class,'game-grid-name') and contains(normalize-space(),'DigiX')]"
            ));
        } else {
            // Generic locator for other games
            gameCard = scrollToElement(By.xpath(
                "//div[contains(@class,'game-grid-name') and contains(normalize-space(),'" + gameName + "')]"
            ));
        }

        js.executeScript("arguments[0].scrollIntoView({block:'center'});", gameCard);
        sleep(1500);

        try {
            gameCard.click();
        } catch (Exception e) {
            js.executeScript("arguments[0].click();", gameCard);
        }

        wait.until(ExpectedConditions.urlContains("game"));
        System.out.println("✅ Opened game: " + gameName);
    }

    private void sleep(int millis) {
        try {
            Thread.sleep(millis);
        } catch (Exception e) {}
    }
}