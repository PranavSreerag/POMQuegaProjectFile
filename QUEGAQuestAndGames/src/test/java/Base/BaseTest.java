package Base;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {

    public WebDriver driver;
    public WebDriverWait wait;
    public Actions act;
    public JavascriptExecutor js;

    public long startTime;
    public long endTime;
    public long gameDuration;

    @BeforeTest
    public void setup() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("user-data-dir=C:/selenium-profile");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-gpu");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(25));
        act = new Actions(driver);
        js = (JavascriptExecutor) driver;

        driver.manage().window().setSize(new Dimension(390, 844));
        driver.get("https://quega-staging.ashontech.in/home");

        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
    }

    @AfterTest
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    public void sleep(int millis) {
        try {
            Thread.sleep(millis);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void jsClick(WebElement element) {
        js.executeScript("arguments[0].click();", element);
    }

    public void scrollIntoView(WebElement element) {
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", element);
    }

    public int parseScore(String scoreText) {
        return (int) Double.parseDouble(
                scoreText.trim()
                         .replace("+", "")
                         .replace(",", "")
        );
    }

    public int parseTimeToMinutes(String timeText) {
        timeText = timeText.trim().toLowerCase();

        int hours = 0;
        int minutes = 0;

        java.util.regex.Matcher hourMatcher = java.util.regex.Pattern
                .compile("(\\d+)\\s*h")
                .matcher(timeText);

        if (hourMatcher.find()) {
            hours = Integer.parseInt(hourMatcher.group(1));
        }

        java.util.regex.Matcher minuteMatcher = java.util.regex.Pattern
                .compile("(\\d+)\\s*m")
                .matcher(timeText);

        if (minuteMatcher.find()) {
            minutes = Integer.parseInt(minuteMatcher.group(1));
        }

        return (hours * 60) + minutes;
    }

    public void startGameTimer() {
        startTime = System.currentTimeMillis();
    }

    public void stopGameTimer() {
        endTime = System.currentTimeMillis();
        gameDuration = endTime - startTime;
    }

    public void printGameDuration(String gameName) {
        System.out.println("⏱️ " + gameName + " Game Duration: " + (gameDuration / 1000.0) + " seconds");
    }
}

