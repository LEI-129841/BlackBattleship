package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes de aceitação (caixa-preta) da User Story 11:
 * "Como jogador, quero poder desistir do jogo (Resign), para terminar uma partida
 * a qualquer momento".
 * <p>
 * Usa o Page Object {@link UserStory11}; esta classe contém apenas código JUnit.
 */
public class UserStory11Test {

    private WebDriver driver;
    private UserStory11 page;

    /** Abre o Chrome com 1280x800 e navega para a página inicial. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1280, 800));
        page = new UserStory11(driver);
        page.openHomePage();
    }

    /** Fecha o browser no fim de cada teste. */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Verifica que o jogador consegue desistir de um jogo contra o robô,
     * que é pedida confirmação e que volta à página da Batalha Naval.
     */
    @Test
    @DisplayName("US11 - Jogador desiste de um jogo contra o robô")
    public void playerCanResignGame() {
        page.openBattleshipPage();
        page.startGameVsRobot();
        page.fireAtFirstCell();
        page.clickResign();

        assertEquals("Are you sure you want to continue?", page.getConfirmationText());

        page.confirmResign();

        assertTrue(page.getCurrentUrl().contains("/battleship"),
                "Depois de desistir devia voltar à página da Batalha Naval");
        assertEquals("Battleship Online", page.getPageTitle());
    }
}