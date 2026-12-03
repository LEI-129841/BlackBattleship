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
 * Page Object da User Story 4: "Como jogador, quero criar um link de jogo para um amigo,
 * para jogarmos juntos sem registo".
 * <p>
 * Gerado a partir do cenário {@code UserStoryTest4} do ficheiro {@code TestSuite_129849.side}.
 */
public class UserStory4 {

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

    /** Botão "Play with a friend" da página da Batalha Naval. */
    @FindBy(xpath = "//button[contains(.,'Play with a friend')]")
    private WebElement playWithFriendButton;

    /** Campo que mostra o link de convite gerado. */
    @FindBy(css = ".copy-text > span")
    private WebElement inviteLink;

    /** Texto "Share this link with a friend" da sala de espera. */
    /** Texto "Share this link with a friend" da sala de espera. */
    @FindBy(xpath = "//*[normalize-space(text())='Share this link with a friend']")
    private WebElement shareText;
    /**
     * Cria o Page Object e inicializa os elementos anotados com {@link FindBy}.
     *
     * @param driver instância do WebDriver usada no teste
     */
    public UserStory4(WebDriver driver) {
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

    /** Cria um jogo com um amigo e espera que a sala de convite carregue. */
    public void createGameWithFriend() {
        wait.until(ExpectedConditions.elementToBeClickable(playWithFriendButton)).click();
        enterNicknameIfAsked();
        wait.until(ExpectedConditions.visibilityOf(inviteLink));
        pause();
    }

    /** @return {@code true} se o link de convite estiver visível */
    public boolean isInviteLinkDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(inviteLink)).isDisplayed();
    }

    /** @return o texto do link de convite */
    public String getInviteLinkText() {
        return wait.until(ExpectedConditions.visibilityOf(inviteLink)).getText().trim();
    }

    /** @return o texto que convida a partilhar o link (lido do DOM, mesmo que o layout o esconda) */
    public String getShareText() {
        wait.until(driver -> !shareText.getAttribute("textContent").isBlank());
        return shareText.getAttribute("textContent").trim();
    }


    private void pause() {
        try {
            Thread.sleep(HUMAN_PAUSE_MS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}