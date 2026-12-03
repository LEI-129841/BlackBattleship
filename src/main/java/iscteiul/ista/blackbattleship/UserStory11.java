package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.WebDriverException;
import java.time.Duration;
import java.util.List;

/**
 * Page Object da User Story 11: "Como jogador, quero poder desistir do jogo (Resign),
 * para terminar uma partida a qualquer momento".
 * <p>
 * Gerado a partir do cenário {@code UserStoryTest11} do ficheiro {@code TestSuite_129849.side}.
 */
public class UserStory11 {

    /** URL da página inicial do papergames.io. */
    public static final String HOME_URL = "https://papergames.io/en/";

    /** Pausa entre passos, para simular o ritmo de um utilizador humano (ms). */
    private static final long HUMAN_PAUSE_MS = 1000;

    /** Nickname usado quando o site pede identificação a um convidado. */
    private static final String NICKNAME = "Tester129849";

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Cartão do jogo Battleship na página inicial. */
    @FindBy(xpath = "//img[@alt='Battleship']")
    private WebElement battleshipCard;

    /** Botão "Play vs robot" da página da Batalha Naval. */
    @FindBy(xpath = "//button[contains(.,'Play vs robot')]")
    private WebElement playVsRobotButton;

    /** Indicação de que é a vez do jogador ("Attack your opponent!"). */
    @FindBy(xpath = "//*[contains(text(),'Attack your opponent')]")
    private WebElement attackPrompt;

    /** Primeira célula (linha 0, coluna 0) do tabuleiro do adversário. */
    @FindBy(css = ".cell-0-0 .circle")
    private WebElement firstOpponentCell;

    /** Botão "Resign" da barra inferior (só aparece depois da primeira jogada). */
    @FindBy(xpath = "//button[normalize-space()='Resign']")
    private WebElement resignButton;

    /** Pergunta da janela de confirmação. */
    @FindBy(css = ".lead")
    private WebElement confirmationText;

    /** Botão vermelho "Resign" da janela de confirmação. */
    @FindBy(css = ".btn-danger")
    private WebElement confirmResignButton;

    /** Título da página da Batalha Naval ("Battleship Online"). */
    @FindBy(css = ".h3")
    private WebElement pageTitle;

    /**
     * Cria o Page Object e inicializa os elementos anotados com {@link FindBy}.
     *
     * @param driver instância do WebDriver usada no teste
     */
    public UserStory11(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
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

    /**
     * Dispara sobre a primeira célula do adversário. Como o robô pode começar a jogar,
     * repete o clique até o jogo aceitar a jogada (o botão "Resign" passa a existir).
     */
    public void fireAtFirstCell() {
        WebDriverWait longWait = new WebDriverWait(driver, Duration.ofSeconds(30));
        longWait.until(d -> {
            try {
                d.findElement(By.cssSelector(".cell-0-0 .circle")).click();
            } catch (WebDriverException e) {
                return false; // a célula ainda não está pronta: tenta outra vez
            }
            return !d.findElements(By.xpath("//button[normalize-space()='Resign']")).isEmpty();
        });
        pause();
    }

    /** Clica em "Resign" e espera pela janela de confirmação. */
    public void clickResign() {
        wait.until(ExpectedConditions.elementToBeClickable(resignButton)).click();
        wait.until(ExpectedConditions.visibilityOf(confirmResignButton));
        pause();
    }

    /** @return o texto da pergunta de confirmação */
    public String getConfirmationText() {
        return wait.until(ExpectedConditions.visibilityOf(confirmationText)).getText().trim();
    }

    /** Confirma a desistência e espera pelo regresso à página da Batalha Naval. */
    public void confirmResign() {
        wait.until(ExpectedConditions.elementToBeClickable(confirmResignButton)).click();
        wait.until(ExpectedConditions.urlContains("/battleship"));
        pause();
    }

    /** @return o texto do título da página */
    public String getPageTitle() {
        return wait.until(ExpectedConditions.visibilityOf(pageTitle)).getText().trim();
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