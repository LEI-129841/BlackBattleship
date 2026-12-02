package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Executa os testes JUnit 5 para garantir que o temporizador do jogador e visivel.
 */
public class PlayerTimerTest {

    private WebDriver driver;
    private PlayerTimerPage playerTimerPage;

    @BeforeEach
    public void setUp() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Substituir pelo URL exato da sala/jogo da Batalha Naval
        driver.get("https://battleship-url-do-jogo.com");

        playerTimerPage = new PlayerTimerPage(driver);
        Thread.sleep(2000); // Pausa para estabilizacao visual
    }

    @Test
    public void testPlayerTimerIsVisible() throws InterruptedException {
        // Valida se o temporizador esta visivel para o jogador
        assertTrue(playerTimerPage.isTimerVisible(), "O temporizador do jogador deve estar visivel.");
        Thread.sleep(1500);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
