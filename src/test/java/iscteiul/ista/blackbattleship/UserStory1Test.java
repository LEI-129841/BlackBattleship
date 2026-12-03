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
 * Testes de aceitação (caixa-preta) da User Story 1:
 * "Como visitante, quero aceder à página da Batalha Naval sem criar conta,
 * para poder jogar de imediato".
 * <p>
 * Usa o Page Object {@link UserStory1}; esta classe contém apenas código JUnit.
 */
public class UserStory1Test {

    private WebDriver driver;
    private UserStory1 page;

    /** Abre o Chrome com 1280x800 e navega para a página inicial. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1280, 800));
        page = new UserStory1(driver);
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
     * Verifica que, a partir da página inicial, o visitante chega à página da Batalha Naval
     * e vê as três formas de jogar.
     */
    @Test
    @DisplayName("US1 - Visitante acede à página da Batalha Naval e vê as opções de jogo")
    public void visitorCanOpenBattleshipPage() {
        page.openBattleshipPage();

        assertTrue(page.getCurrentUrl().contains("/battleship"),
                "O URL devia conter /battleship");
        assertEquals("Battleship Online", page.getPageTitle());
        assertTrue(page.isPlayWithFriendButtonDisplayed(), "Falta o botão 'Play with a friend'");
        assertTrue(page.isPlayVsRobotButtonDisplayed(), "Falta o botão 'Play vs robot'");
        assertTrue(page.isPlayOnlineButtonDisplayed(), "Falta o botão 'Play online'");
    }
}