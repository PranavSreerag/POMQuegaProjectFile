package Games;

import org.openqa.selenium.WebDriver;

import Pages.EscapeTrackPage;

public class EscapeTrackTest {

    public int playGame(WebDriver driver) throws Exception {

        EscapeTrackPage escapeTrackPage = new EscapeTrackPage(driver);

        escapeTrackPage.clickStart();
        Thread.sleep(3000);

        escapeTrackPage.focusCanvas();

        System.out.println("🎮 Escape Track started");

        // Let the game run for some time
        Thread.sleep(5000);

        // If Escape Track gives XP popup later, return real XP here
        return 0;
    }
}
