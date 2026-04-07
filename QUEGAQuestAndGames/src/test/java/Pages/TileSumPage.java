package Pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TileSumPage {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    By startBtn = By.cssSelector(".game-start-btn");
    By bodyTag = By.tagName("body");
    By tileElements = By.className("tile");

    public TileSumPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(25));
        this.js = (JavascriptExecutor) driver;
    }

    public void clickStart() {
        js.executeScript("window.scrollBy(0,700);");

        WebElement start = wait.until(ExpectedConditions.elementToBeClickable(startBtn));
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", start);
        js.executeScript("arguments[0].click();", start);

        System.out.println("▶️ TileSum Start clicked");
    }

    public void pressArrowDown() {
        wait.until(ExpectedConditions.presenceOfElementLocated(bodyTag)).sendKeys(Keys.ARROW_DOWN);
    }

    public void pressArrowRight() {
        wait.until(ExpectedConditions.presenceOfElementLocated(bodyTag)).sendKeys(Keys.ARROW_RIGHT);
    }

    public void pressArrowUp() {
        wait.until(ExpectedConditions.presenceOfElementLocated(bodyTag)).sendKeys(Keys.ARROW_UP);
    }

    public void pressArrowLeft() {
        wait.until(ExpectedConditions.presenceOfElementLocated(bodyTag)).sendKeys(Keys.ARROW_LEFT);
    }

    public void printBoardState() {
        List<WebElement> tiles = driver.findElements(tileElements);

        if (tiles.isEmpty()) {
            System.out.println("⚠️ Board appears empty or still loading...");
            return;
        }

        System.out.println("🧩 Current Board State:");

        for (WebElement tile : tiles) {
            try {
                String text = tile.getText().trim();
                String classes = tile.getAttribute("class");

                String position = extractPosition(classes);

                if (!text.isEmpty()) {
                    System.out.println("   Tile Found: Value [" + text + "] at Position [" + position + "]");
                }
            } catch (Exception e) {
                System.out.println("⚠️ Could not read one tile: " + e.getMessage());
            }
        }
    }

    private String extractPosition(String classes) {
        try {
            java.util.regex.Matcher matcher = java.util.regex.Pattern
                    .compile("tile-position-(\\d+)-(\\d+)")
                    .matcher(classes);

            if (matcher.find()) {
                return matcher.group(1) + "," + matcher.group(2);
            }
        } catch (Exception e) {
        }

        return "unknown";
    }
}
