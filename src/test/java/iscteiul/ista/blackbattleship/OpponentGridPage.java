package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * Trata a interacao com a grelha de ataque do adversario e a realizacao de disparos.
 */
public class OpponentGridPage{

    private WebDriver driver;
    private WebDriverWait wait;

    // Seletor para a primeira celula/quadricula disponivel na grelha do adversario
    @FindBy(css = ".opponent-grid .cell, [data-test='opponent-cell'], .board-cell")
    private WebElement firstOpponentCell;

    // Indicador visual de estado do jogo ou impacto do tiro
    @FindBy(css = ".game-status, .board-impact, .fire-result")
    private WebElement gameStatus;

    public OpponentGridPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    /**
     * Verifica se a grelha do adversario esta visivel na pagina.
     * @return true se a celula da grelha estiver visivel, false caso contrario.
     */
    public boolean isOpponentGridVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(firstOpponentCell)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Efetua um disparo clicando numa celula da grelha do adversario.
     */
    public void clickOpponentCell() {
        wait.until(ExpectedConditions.elementToBeClickable(firstOpponentCell));
        firstOpponentCell.click();
    }
}
