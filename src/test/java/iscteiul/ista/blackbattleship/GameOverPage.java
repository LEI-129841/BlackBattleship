package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * Encapsula a interacao com o ecra de fim de jogo, estatisticas (nivel, recompensas) e botoes de saida/reiniciar.
 */
public class GameOverPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Seletor para o painel ou informacoes de fim de jogo (nivel, moedas)
    @FindBy(css = ".game-over-screen, .end-game-stats, [data-test='game-over-modal']")
    private WebElement gameOverModal;

    // Seletor para o botao de jogar novamente ("Play again")
    @FindBy(css = ".btn-play-again, [data-test='play-again-btn'], button:contains('Play again')")
    private WebElement playAgainButton;

    // Seletor para o botao de sair da sala ("Leave room")
    @FindBy(css = ".btn-leave, [data-test='leave-room-btn'], button:contains('Leave room')")
    private WebElement leaveRoomButton;

    public GameOverPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    /**
     * Verifica se o ecra/painel de fim de jogo esta visivel.
     * @return true se o ecra final estiver visivel.
     */
    public boolean isGameOverModalVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(gameOverModal)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Clica no botao para jogar novamente.
     */
    public void clickPlayAgain() {
        wait.until(ExpectedConditions.elementToBeClickable(playAgainButton));
        playAgainButton.click();
    }

    /**
     * Clica no botao para sair da sala.
     */
    public void clickLeaveRoom() {
        wait.until(ExpectedConditions.elementToBeClickable(leaveRoomButton));
        leaveRoomButton.click();
    }
}
