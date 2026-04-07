package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class ProfilePage {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    By gamesPlayed = By.cssSelector("div[class='profile-stat-card-new profile-stat-card-games profile-stat-card-clickable'] div[class='profile-stat-value-new']");
    By activeTime = By.cssSelector("div.history-pvc-active-time-value span");
    By overallXP = By.cssSelector("div[class='history-pvc-stat-box'] div[class='history-pvc-stat-value']");

    public ProfilePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(25));
        this.js = (JavascriptExecutor) driver;
    }

    public void openProfile() {
        driver.navigate().to("https://quega-staging.ashontech.in/profile-view");
    }

    public void scrollProfileStats() {
        js.executeScript("window.scrollBy(0,700);");
    }

    public int getGamesPlayed() {
        return parseScore(wait.until(ExpectedConditions.visibilityOfElementLocated(gamesPlayed)).getText());
    }

    public String getActiveTimeText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(activeTime)).getText();
    }

    public int getOverallXP() {
        return parseScore(wait.until(ExpectedConditions.visibilityOfElementLocated(overallXP)).getText());
    }

    private int parseScore(String scoreText) {
        return (int) Double.parseDouble(scoreText.trim().replace("+", "").replace(",", ""));
    }
}