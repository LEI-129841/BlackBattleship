package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Executa os testes automatizados JUnit 5 para validar os disparos na grelha do adversario.
 */
public class OpponentGridTest {

    private WebDriver driver;
    private OpponentGridPage opponentGridPage;

    @BeforeEach
    public void setUp() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Substituir pelo URL exato da sala/jogo da Batalha Naval
        driver.get("https://battleship-url-do-jogo.com");

        opponentGridPage = new OpponentGridPage(driver);
        Thread.sleep(2000); // Pausa para estabilizacao visual do ambiente
    }

    @Test
    public void testDisparoGrelhaAdversario() throws InterruptedException {
        // Valida se a grelha do adversario esta carregada
        assertTrue(opponentGridPage.isOpponentGridVisible(), "A grelha do adversario deve estar visivel.");

        // Realiza o disparo na celula
        opponentGridPage.clickOpponentCell();

        // Tempo de espera para simular o tempo de resposta visual humano
        Thread.sleep(1500);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
