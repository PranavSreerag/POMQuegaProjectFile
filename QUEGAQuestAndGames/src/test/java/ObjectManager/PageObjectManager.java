package ObjectManager;

import org.openqa.selenium.WebDriver;

import Pages.DigiXPage;
//import Pages.EscapeTrackPage;
import Pages.HomePage;
import Pages.LobbyPage;
//import Pages.MergeFourPage;
import Pages.ProfilePage;
import Pages.TileSumPage;

public class PageObjectManager {

    WebDriver driver;

    private HomePage homePage;
    private LobbyPage lobbyPage;
    private ProfilePage profilePage;
    private DigiXPage digiXPage;
   // private EscapeTrackPage escapeTrackPage;
   // private MergeFourPage mergeFourPage;
    private TileSumPage tileSumPage;

    public PageObjectManager(WebDriver driver) {
        this.driver = driver;
    }

    public HomePage getHomePage() {
        return (homePage == null) ? homePage = new HomePage(driver) : homePage;
    }

    public LobbyPage getLobbyPage() {
        return (lobbyPage == null) ? lobbyPage = new LobbyPage(driver) : lobbyPage;
    }

    public ProfilePage getProfilePage() {
        return (profilePage == null) ? profilePage = new ProfilePage(driver) : profilePage;
    }

    public DigiXPage getDigiXPage() {
        return (digiXPage == null) ? digiXPage = new DigiXPage(driver) : digiXPage;
    }

    /*
    public EscapeTrackPage getEscapeTrackPage() {
        return (escapeTrackPage == null) ? escapeTrackPage = new EscapeTrackPage(driver) : escapeTrackPage;
    }

    public MergeFourPage getMergeFourPage() {
        return (mergeFourPage == null) ? mergeFourPage = new MergeFourPage(driver) : mergeFourPage;
    }*/

    public TileSumPage getTileSumPage() {
        return (tileSumPage == null) ? tileSumPage = new TileSumPage(driver) : tileSumPage;
    }
}