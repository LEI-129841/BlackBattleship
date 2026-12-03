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
 * Testes de aceitação (caixa-preta) da User Story 3:
 * "Como jogador, quero jogar contra o robô, para poder jogar a qualquer hora
 * sem adversário humano".
 * <p>
 * Usa o Page Object {@link UserStory3}; esta classe contém apenas código JUnit.
 */
public class UserStory3Test {

    private WebDriver driver;
    private UserStory3 page;


    /** Abre o Chrome com 1280x800 e navega para a página inicial. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1280, 800));
        page = new UserStory3(driver);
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
     * Verifica que o jogador consegue iniciar um jogo contra o robô
     * e que a sala de jogo mostra o adversário e o seu tabuleiro.
     */
    @Test
    @DisplayName("US3 - Jogador inicia um jogo contra o robô")
    public void playerCanStartGameAgainstRobot() {
        page.openBattleshipPage();
        page.startGameVsRobot();

        assertTrue(page.getCurrentUrl().contains("/r/"),
                "O URL devia ser o de uma sala de jogo (/r/...)");
        assertEquals("Paper Man", page.getOpponentName());
        assertEquals("Your boats", page.getOwnBoardHeader());
    }
}