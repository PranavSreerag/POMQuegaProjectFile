package Games;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;
import java.util.List;
import Base.BaseTest;

public class TILESUM extends BaseTest {

    @Test(priority = 1, enabled = true)
    public void DigiX() throws Exception {
        // 1. Navigate to Lobby
        driver.navigate().to("https://quega-staging.ashontech.in/lobby");
        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));

        // 2. Find and Click TileSum
        WebElement Tilesum = driver.findElement(
                By.xpath("//div[contains(@class,'game-grid-name')][normalize-space()='TileSum']")
        ); 
        //Tilesum.click();
        sleep(1000);
        scrollIntoView(Tilesum);
        sleep(3000);
        jsClick(Tilesum);

        // 3. Wait for Game Page and Start
        wait.until(ExpectedConditions.urlContains("game"));
        System.out.println("✅ TILESUM opened");
        
        js.executeScript("window.scrollBy(0,700);");
        WebElement start = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".game-start-btn")));
        jsClick(start);
        System.out.println("▶️ TILESUM Start clicked");
        sleep(3000);

        // ==========================================
        // 4. AUTOMATION LOOP (The "Brain")
        // ==========================================
        for (int i = 0; i < 1000; i++) { // Run for 50 moves
            try {
                System.out.println("--- Move #" + (i + 1) + " ---");
                printBoardState();

                // Simple Corner Strategy: Down then Right
                // If stuck, it will naturally try the next move in the next iteration
                if (i % 2 == 0) {
                    driver.findElement(By.tagName("body")).sendKeys(Keys.ARROW_DOWN);
                } else {
                    driver.findElement(By.tagName("body")).sendKeys(Keys.ARROW_RIGHT);
                    driver.findElement(By.tagName("body")).sendKeys(Keys.ARROW_UP);
                    driver.findElement(By.tagName("body")).sendKeys(Keys.ARROW_LEFT);
                }
                

                // Small sleep to let the merge animation finish
                Thread.sleep(1000); 
                
            } catch (Exception e) {
                System.out.println("⚠️ Move interrupted: " + e.getMessage());
                break;
            }
        }
    }

    /**
     * Scrapes the board to find tile values and positions
     */
    private void printBoardState() {
        List<WebElement> tiles = driver.findElements(By.className("tile"));
        if (tiles.isEmpty()) {
            System.out.println("Board appears empty or loading...");
            return;
        }

        for (WebElement tile : tiles) {
            String text = tile.getText();
            sleep(1000);
            String classes = tile.getAttribute("class");
            sleep(1000);
            
            // Extract position from class (e.g., "tile-position-2-3")
            String position = "unknown";
            if (classes.contains("tile-position-")) {
                position = classes.substring(classes.indexOf("tile-position-") + 14, 
                                          classes.indexOf("tile-position-") + 17);
            }
            
            if (!text.isEmpty()) {
                System.out.println("Tile Found: Value [" + text + "] at Position [" + position + "]");
            }
        }
    }
}