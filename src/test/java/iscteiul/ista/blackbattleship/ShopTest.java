package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class para a User Story 18 (US18).
 * Executa os testes JUnit 5 para validar o acesso e navegacao na loja de personalizacao.
 */
public class ShopTest {

    private WebDriver driver;
    private ShopPage shopPage;

    @BeforeEach
    public void setUp() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Navega diretamente para a pagina da loja (/en/shop) ou para a pagina principal
        driver.get("https://battleship-url-do-jogo.com/en/shop");

        shopPage = new ShopPage(driver);
        Thread.sleep(2000); // Pausa para estabilizacao visual
    }

    @Test
    public void testAccessShopCategories() throws InterruptedException {
        // Valida se a loja esta acessivel e visivel
        assertTrue(shopPage.isShopVisible(), "A pagina da loja deve estar visivel.");

        // Clica numa categoria da loja
        shopPage.clickShopCategory();
        Thread.sleep(1500);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
