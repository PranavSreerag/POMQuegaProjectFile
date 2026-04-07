package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Base.BaseTest;
import ObjectManager.GameObjectManager;
import ObjectManager.PageObjectManager;

public class GameRunnerTest extends BaseTest {

    PageObjectManager pom;
    GameObjectManager gom;

    @BeforeClass
    public void initializeManagers() {
        pom = new PageObjectManager(driver);
        gom = new GameObjectManager(driver);

        pom.getHomePage().openGamesTab();
        sleep(2000);
    }

    // ==========================================
    // ENABLE / DISABLE GAMES HERE
    // ==========================================

    @Test(priority = 1, enabled = true)
    public void runDigiX() throws Exception {
        runGameFlow("DigiX", true);
    }

    @Test(priority = 2, enabled = false)
    public void runEscapeTrack() throws Exception {
        runGameFlow("Escape Track", true);
    }

    @Test(priority = 3, enabled = false)
    public void runMergeFour() throws Exception {
        runGameFlow("Merge Four", false);
    }

    @Test(priority = 4, enabled = true)
    public void runTileSum() throws Exception {
        runGameFlow("TileSum", false);
    }
 
    // ==========================================
    // COMMON GAME FLOW
    // ==========================================
    public void runGameFlow(String gameName, boolean validateXP) throws Exception {

        System.out.println("\n=========================================");
        System.out.println("🎮 RUNNING GAME: " + gameName);
        System.out.println("=========================================");

        // =========================
        // PROFILE BEFORE
        // =========================
        pom.getProfilePage().openProfile();
        sleep(3000);
        pom.getProfilePage().scrollProfileStats();
        sleep(2000);

        int gamesPlayedBefore = pom.getProfilePage().getGamesPlayed();
        String beforeTimeText = pom.getProfilePage().getActiveTimeText();
        int beforeTimeMinutes = parseTimeToMinutes(beforeTimeText);
        int overallXPBefore = pom.getProfilePage().getOverallXP();

        System.out.println("🎯 Games Played Before: " + gamesPlayedBefore);
        System.out.println("⏱️ Time Before: " + beforeTimeText);
        System.out.println("🎯 Overall XP Before: " + overallXPBefore);

        // =========================
        // OPEN GAME
        // =========================
        pom.getLobbyPage().openLobby();
        sleep(2000);

        pom.getLobbyPage().openGame(gameName);
        sleep(3000);

        startGameTimer();

        int xpGained = 0;

        // =========================
        // RUN GAME LOGIC
        // =========================
        switch (gameName.toLowerCase()) {
            case "digix":
                xpGained = gom.getDigiXGame().playGame(driver);
                break;

            case "escape track":
                xpGained = gom.getEscapeTrackGame().playGame(driver);
                break;

                /*
            case "merge four":
                xpGained = gom.getMergeFourGame().playGame(driver);
                break;

            case "tilesum":
                xpGained = gom.getTileSumGame().playGame(driver);
                break;*/

            default:
                throw new IllegalArgumentException("❌ Unknown game: " + gameName);
        }

        stopGameTimer();
        printGameDuration(gameName);

        System.out.println("🏆 XP Gained in " + gameName + ": " + xpGained);

        // =========================
        // PROFILE AFTER
        // =========================
        pom.getProfilePage().openProfile();
        sleep(3000);
        pom.getProfilePage().scrollProfileStats();
        sleep(2000);

        int gamesPlayedAfter = pom.getProfilePage().getGamesPlayed();
        String afterTimeText = pom.getProfilePage().getActiveTimeText();
        int afterTimeMinutes = parseTimeToMinutes(afterTimeText);
        int overallXPAfter = pom.getProfilePage().getOverallXP();

        System.out.println("🎯 Games Played After: " + gamesPlayedAfter);
        System.out.println("⏱️ Time After: " + afterTimeText);
        System.out.println("🎯 Overall XP After: " + overallXPAfter);

        // =========================
        // ASSERTIONS
        // =========================
        Assert.assertEquals(gamesPlayedAfter, gamesPlayedBefore + 1,
                "❌ Games played count did not increase correctly.");

        Assert.assertTrue(afterTimeMinutes >= beforeTimeMinutes,
                "❌ Profile active time did not increase.");

        if (validateXP) {
            Assert.assertEquals(overallXPAfter, overallXPBefore + xpGained,
                    "❌ Overall XP did not increase correctly.");
        }

        System.out.println("✅ " + gameName + " completed successfully");
    }
}