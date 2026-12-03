package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object da User Story 1: "Como visitante, quero aceder à página da Batalha Naval
 * sem criar conta, para poder jogar de imediato".
 * <p>
 * Encapsula os localizadores e as interações com a página inicial do papergames.io
 * e com a página da Batalha Naval, segundo o padrão Page Object Model.
 * Gerado a partir do cenário {@code UserStoryTest1} do ficheiro {@code TestSuite_129849.side}.
 */
public class UserStory1 {

    /** URL da página inicial do papergames.io. */
    public static final String HOME_URL = "https://papergames.io/en/";

    /** Pausa entre passos, para simular o ritmo de um utilizador humano (ms). */
    private static final long HUMAN_PAUSE_MS = 1000;

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Cartão do jogo Battleship na página inicial. */
    @FindBy(xpath = "//img[@alt='Battleship']")
    private WebElement battleshipCard;

    /** Título da página da Batalha Naval ("Battleship Online"). */
    @FindBy(css = ".h3")
    private WebElement pageTitle;

    /** Botão "Play with a friend". */
    @FindBy(xpath = "//button[contains(.,'Play with a friend')]")
    private WebElement playWithFriendButton;

    /** Botão "Play vs robot". */
    @FindBy(xpath = "//button[contains(.,'Play vs robot')]")
    private WebElement playVsRobotButton;

    /** Botão "Play online". */
    @FindBy(xpath = "//button[contains(.,'Play online')]")
    private WebElement playOnlineButton;

    /**
     * Cria o Page Object e inicializa os elementos anotados com {@link FindBy}.
     *
     * @param driver instância do WebDriver usada no teste
     */
    public UserStory1(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    /** Abre a página inicial do papergames.io. */
    public void openHomePage() {
        driver.get(HOME_URL);
        pause();
    }

    /** Clica no cartão Battleship e espera que a página da Batalha Naval carregue. */
    public void openBattleshipPage() {
        wait.until(ExpectedConditions.elementToBeClickable(battleshipCard)).click();
        wait.until(ExpectedConditions.urlContains("/battleship"));
        pause();
    }

    /** @return o texto do título da página */
    public String getPageTitle() {
        return wait.until(ExpectedConditions.visibilityOf(pageTitle)).getText();
    }

    /** @return {@code true} se o botão "Play with a friend" estiver visível */
    public boolean isPlayWithFriendButtonDisplayed() {
        return isVisible(playWithFriendButton);
    }

    /** @return {@code true} se o botão "Play vs robot" estiver visível */
    public boolean isPlayVsRobotButtonDisplayed() {
        return isVisible(playVsRobotButton);
    }

    /** @return {@code true} se o botão "Play online" estiver visível */
    public boolean isPlayOnlineButtonDisplayed() {
        return isVisible(playOnlineButton);
    }

    /** @return o URL atual do browser */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    private boolean isVisible(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element)).isDisplayed();
    }

    private void pause() {
        try {
            Thread.sleep(HUMAN_PAUSE_MS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}