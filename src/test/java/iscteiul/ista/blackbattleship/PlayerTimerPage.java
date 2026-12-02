package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * Encapsula a validacao dos temporizadores de cada jogador no ecra de jogo.
 */
public class PlayerTimerPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Seletor para o relogio/temporizador visivel dos jogadores
    @FindBy(css = ".timer, .player-timer, [data-test='player-timer'], .clock")
    private WebElement playerTimer;

    public PlayerTimerPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    /**
     * Verifica se o temporizador do jogador esta visivel na pagina.
     * @return true se o temporizador estiver visivel.
     */
    public boolean isTimerVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(playerTimer)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
