package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class DigiXPage {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    By DigiXOption = By.cssSelector("body > div:nth-child(2) > div:nth-child(1) > div:nth-child(1) > div:nth-child(2) > section:nth-child(5) > div:nth-child(1) > div:nth-child(8) > div:nth-child(2)");
    By xpValue = By.cssSelector("div[class='leaderboard-list'] div:nth-child(2) div:nth-child(4)");
    By startBtn = By.cssSelector(".game-start-btn");
    By yesBtn = By.xpath("//button[normalize-space()='Yes']");
    By winScore = By.xpath("//div[@class='win-stat-value']");
    By doneBtn = By.xpath("//button[@class='btn-win-done']");
    By backBtn = By.cssSelector("button.game-page-back-btn");

    public void clickGame() {
    	WebElement closeButton =wait.until(ExpectedConditions.elementToBeClickable(DigiXOption));
        closeButton.click();
    	
    }
    
    public DigiXPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(25));
        this.js = (JavascriptExecutor) driver;
    }

    public int getXPValue() {
        return parseScore(wait.until(ExpectedConditions.visibilityOfElementLocated(xpValue)).getText());
    }

    public void clickStart() {
        WebElement start = wait.until(ExpectedConditions.elementToBeClickable(startBtn));
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", start);
        js.executeScript("arguments[0].click();", start);
        System.out.println("▶️ DigiX Start clicked");
    }

    public void closeGame() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(10));
            By closeBtnLocator = By.cssSelector("i.fa-times, .close-btn, [class*='close']");
            WebElement closeButton = shortWait.until(ExpectedConditions.elementToBeClickable(closeBtnLocator));
            closeButton.click();
        } catch (Exception e) {
            WebElement closeButton = driver.findElement(By.xpath("//i[contains(@class, 'fa-times')]/.."));
            js.executeScript("arguments[0].click();", closeButton);
        }
    }

    public void confirmClose() {
        wait.until(ExpectedConditions.elementToBeClickable(yesBtn)).click();
    }

    public int getWinScore() {
        return parseScore(wait.until(ExpectedConditions.visibilityOfElementLocated(winScore)).getText());
    }

    public void clickDone() {
        wait.until(ExpectedConditions.elementToBeClickable(doneBtn)).click();
    }

    public void clickBack() {
        try {
            WebElement back = wait.until(ExpectedConditions.elementToBeClickable(backBtn));
            js.executeScript("arguments[0].click();", back);
        } catch (Exception e) {
            WebElement fallback = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[name()='svg']/ancestor::button[1]")
            ));
            js.executeScript("arguments[0].click();", fallback);
        }
    }

    private int parseScore(String scoreText) {
        return (int) Double.parseDouble(scoreText.trim().replace("+", "").replace(",", ""));
    }
}