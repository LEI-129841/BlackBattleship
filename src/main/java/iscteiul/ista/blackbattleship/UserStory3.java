package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object da User Story 3: "Como jogador, quero jogar contra o robô,
 * para poder jogar a qualquer hora sem adversário humano".
 * <p>
 * Gerado a partir do cenário {@code UserStoryTest3} do ficheiro {@code TestSuite_129849.side}.
 */
public class UserStory3 {

    /** URL da página inicial do papergames.io. */
    public static final String HOME_URL = "https://papergames.io/en/";

    /** Pausa entre passos, para simular o ritmo de um utilizador humano (ms). */
    private static final long HUMAN_PAUSE_MS = 1000;

    private final WebDriver driver;
    private final WebDriverWait wait;
    private static final String NICKNAME = "Tester129849";

    /** Cartão do jogo Battleship na página inicial. */
    @FindBy(xpath = "//img[@alt='Battleship']")
    private WebElement battleshipCard;

    /** Botão "Play vs robot" da página da Batalha Naval. */
    @FindBy(xpath = "//button[contains(.,'Play vs robot')]")
    private WebElement playVsRobotButton;

    /** Nome do adversário robô no cabeçalho do jogo. */
    @FindBy(xpath = "//*[normalize-space(text())='Paper Man']")
    private WebElement opponentName;

    /** Cabeçalho do tabuleiro do jogador ("Your boats"). */
    @FindBy(css = ".current-player .header")
    private WebElement ownBoardHeader;

    /**
     * Cria o Page Object e inicializa os elementos anotados com {@link FindBy}.
     *
     * @param driver instância do WebDriver usada no teste
     */
    public UserStory3(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    /** Abre a página inicial do papergames.io e fecha a janela de cookies, se aparecer. */
    public void openHomePage() {
        driver.get(HOME_URL);
        dismissCookieConsent();
        pause();
    }

    /**
     * Fecha a janela de consentimento de cookies (Google Funding Choices), se aparecer.
     * Escolhe "Do not consent" quando essa opção existe; caso contrário, "Consent".
     */
    public void dismissCookieConsent() {
        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
        try {
            shortWait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".fc-consent-root")));
        } catch (TimeoutException e) {
            return; // a janela não apareceu: nada a fazer
        }
        List<WebElement> doNotConsent = driver.findElements(By.cssSelector(".fc-cta-do-not-consent"));
        if (!doNotConsent.isEmpty() && doNotConsent.get(0).isDisplayed()) {
            doNotConsent.get(0).click();
        } else {
            driver.findElement(By.cssSelector(".fc-cta-consent")).click();
        }
        shortWait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".fc-consent-root")));
        pause();
    }

    /**
     * Preenche o nickname e carrega em "Continue" se o site mostrar a janela "Who are you?"
     * (acontece quando o browser entra como convidado).
     */
    public void enterNicknameIfAsked() {
        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement nicknameInput;
        try {
            nicknameInput = shortWait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[normalize-space()='Who are you?']/ancestor::*[.//input][1]//input")));
        } catch (TimeoutException e) {
            return; // a janela não apareceu: nada a fazer
        }
        nicknameInput.clear();
        nicknameInput.sendKeys(NICKNAME);
        pause();
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space()='Continue']"))).click();
        pause();
    }

    /** Clica no cartão Battleship e espera que a página da Batalha Naval carregue. */
    public void openBattleshipPage() {
        wait.until(ExpectedConditions.elementToBeClickable(battleshipCard)).click();
        wait.until(ExpectedConditions.urlContains("/battleship"));
        pause();
    }

    /** Inicia um jogo contra o robô e espera que a sala de jogo abra. */
    public void startGameVsRobot() {
        wait.until(ExpectedConditions.elementToBeClickable(playVsRobotButton)).click();
        enterNicknameIfAsked();
        wait.until(ExpectedConditions.urlContains("/r/"));
        pause();
    }

    /** @return o nome do adversário mostrado no cabeçalho */
    public String getOpponentName() {
        return wait.until(ExpectedConditions.visibilityOf(opponentName)).getText().trim();
    }

    /** @return o texto do cabeçalho do tabuleiro do jogador */
    public String getOwnBoardHeader() {
        return wait.until(ExpectedConditions.visibilityOf(ownBoardHeader)).getText().trim();
    }

    /** @return o URL atual do browser */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    private void pause() {
        try {
            Thread.sleep(HUMAN_PAUSE_MS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}