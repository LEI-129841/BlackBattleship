package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Executa os testes JUnit 5 para validar o ecra de fim de jogo e as opcoes disponiveis.
 */
public class GameOverTest {

    private WebDriver driver;
    private GameOverPage gameOverPage;

    @BeforeEach
    public void setUp() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Substituir pelo URL exato da sala/jogo da Batalha Naval
        driver.get("https://battleship-url-do-jogo.com");

        gameOverPage = new GameOverPage(driver);
        Thread.sleep(2000); // Pausa para estabilizacao visual
    }

    @Test
    public void testGameOverScreenAndActions() throws InterruptedException {
        // Valida se o ecra final aparece (ou se simulamos a presenca do painel)
        assertTrue(gameOverPage.isGameOverModalVisible(), "O ecra de fim de jogo deve estar visivel.");

        // Testa a interacao com o botao de sair da sala (ou jogar novamente)
        gameOverPage.clickLeaveRoom();
        Thread.sleep(1500);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
