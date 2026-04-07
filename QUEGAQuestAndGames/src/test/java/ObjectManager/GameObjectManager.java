package ObjectManager;

import org.openqa.selenium.WebDriver;

import Games.DigiXTest;
import Games.EscapeTrackTest;
import Games.MergeFourTest;
import Games.TILESUM;

public class GameObjectManager {

    private DigiXTest digiXGame;
    private EscapeTrackTest escapeTrackGame;
    private MergeFourTest mergeFourGame;
    private TILESUM tileSumGame;

    public GameObjectManager(WebDriver driver) {
    }

    public DigiXTest getDigiXGame() {
        return (digiXGame == null) ? digiXGame = new DigiXTest() : digiXGame;
    }

    public EscapeTrackTest getEscapeTrackGame() {
        return (escapeTrackGame == null) ? escapeTrackGame = new EscapeTrackTest() : escapeTrackGame;
    }

    public MergeFourTest getMergeFourGame() {
        return (mergeFourGame == null) ? mergeFourGame = new MergeFourTest() : mergeFourGame;
    }

    public TILESUM getTileSumGame() {
        return (tileSumGame == null) ? tileSumGame = new TILESUM() : tileSumGame;
    }
}