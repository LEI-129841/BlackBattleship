package testsuite_129849.pages;

import com.codeborne.selenide.SelenideDriver;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * Page Object (Selenide + Page Factory) da User Story 11:
 * "Como jogador, quero poder desistir do jogo (Resign), para terminar uma partida
 * a qualquer momento".
 */
public class UserStory11 extends PapergamesPage {

    /** Botão "Play vs robot" da página da Batalha Naval. */
    @FindBy(xpath = "//button[contains(.,'Play vs robot')]")
    private SelenideElement playVsRobotButton;

    /** Botão "Resign" da barra inferior (só aparece depois da primeira jogada). */
    @FindBy(xpath = "//button[normalize-space()='Resign']")
    private SelenideElement resignButton;

    /** Pergunta da janela de confirmação. */
    @FindBy(css = ".lead")
    private SelenideElement confirmationText;

    /** Botão vermelho "Resign" da janela de confirmação. */
    @FindBy(css = ".btn-danger")
    private SelenideElement confirmResignButton;

    /** Título da página da Batalha Naval ("Battleship Online"). */
    @FindBy(css = ".h3")
    private SelenideElement pageTitle;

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

    /**
     * Dispara sobre a primeira célula do adversário. Como o robô pode começar a jogar,
     * repete o clique até o jogo aceitar a jogada (o botão "Resign" passa a existir).
     *
     * @param browser instância do Selenide usada no teste
     */
    public void fireAtFirstCell(SelenideDriver browser) {
        browser.Wait().withTimeout(Duration.ofSeconds(30)).until(driver -> {
            try {
                driver.findElement(By.cssSelector(".cell-0-0 .circle")).click();
            } catch (WebDriverException e) {
                return false; // a célula ainda não está pronta: tenta outra vez
            }
            return !driver.findElements(By.xpath("//button[normalize-space()='Resign']")).isEmpty();
        });
    }

    /** Clica em "Resign" e espera pela janela de confirmação. */
    public void clickResign() {
        resignButton.shouldBe(visible).click();
        confirmResignButton.shouldBe(visible);
    }

    /**
     * Confirma a desistência e espera pelo regresso à página da Batalha Naval.
     *
     * @param browser instância do Selenide usada no teste
     */
    public void confirmResign(SelenideDriver browser) {
        confirmResignButton.shouldBe(visible).click();
        browser.webdriver().shouldHave(urlContaining("/battleship"));
    }

    /** @return a pergunta da janela de confirmação */
    public SelenideElement getConfirmationText() {
        return confirmationText;
    }

    /** @return o título da página */
    public SelenideElement getPageTitle() {
        return pageTitle;
    }
}
