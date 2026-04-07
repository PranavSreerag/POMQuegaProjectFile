package Games;

import org.openqa.selenium.WebDriver;

import Pages.DigiXPage;

public class DigiXTest {

    public int playGame(WebDriver driver) throws Exception {

        DigiXPage digiXPage = new DigiXPage(driver);

        int beforeXP = digiXPage.getXPValue();
        System.out.println("🎯 DigiX XP Before: " + beforeXP);

        digiXPage.clickGame();
        Thread.sleep(5000);
        
        digiXPage.clickStart();
        Thread.sleep(5000);

        digiXPage.closeGame();
        Thread.sleep(3000);

        digiXPage.confirmClose();
        Thread.sleep(3000);

        int winXP = digiXPage.getWinScore();
        System.out.println("🏆 XP gained in-game: " + winXP);

        digiXPage.clickDone();
        Thread.sleep(3000);

        int afterXP = digiXPage.getXPValue();
        int expectedXP = beforeXP + winXP;

        System.out.println("🎯 DigiX XP After: " + afterXP);
        System.out.println("🎯 Expected DigiX XP After: " + expectedXP);

        digiXPage.clickBack();
        Thread.sleep(3000);

        return winXP;
    }
}