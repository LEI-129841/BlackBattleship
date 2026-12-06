package testsuite_129849.pages;

import com.codeborne.selenide.SelenideDriver;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * Page Object (Selenide + Page Factory) da User Story 3:
 * "Como jogador, quero jogar contra o robô, para poder jogar a qualquer hora
 * sem adversário humano".
 */
public class UserStory3 extends PapergamesPage {

    /** Botão "Play vs robot" da página da Batalha Naval. */
    @FindBy(xpath = "//button[contains(.,'Play vs robot')]")
    private SelenideElement playVsRobotButton;

    /** Nome do adversário robô no cabeçalho do jogo. */
    @FindBy(xpath = "//*[normalize-space(text())='Paper Man']")
    private SelenideElement opponentName;

    /** Cabeçalho do tabuleiro do jogador ("Your boats"). */
    @FindBy(css = ".current-player .header")
    private SelenideElement ownBoardHeader;

    /**
     * Inicia um jogo contra o robô e espera que a sala de jogo abra.
     *
     * @param browser instância do Selenide usada no teste
     */
    public void startGameVsRobot(SelenideDriver browser) {
        playVsRobotButton.shouldBe(visible).click();
        enterNicknameIfAsked(browser);
        browser.webdriver().shouldHave(urlContaining("/r/"));
    }

    /** @return o nome do adversário */
    public SelenideElement getOpponentName() {
        return opponentName;
    }

    /** @return o cabeçalho do tabuleiro do jogador */
    public SelenideElement getOwnBoardHeader() {
        return ownBoardHeader;
    }
}
