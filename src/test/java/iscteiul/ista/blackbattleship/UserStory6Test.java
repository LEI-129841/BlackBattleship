package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Testes de aceitação (caixa-preta) da UserStoryTest6.
 */
public class UserStory6Test {

    private WebDriver driver;
    private UserStory6 userStoryPage;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1280, 800));
        userStoryPage = new UserStory6(driver);
        userStoryPage.openHomePage();
    }

    @Test
    @DisplayName("US6 - Seleção automática e clique no tabuleiro contra robô")
    public void testUserStory6() {
        userStoryPage.selectBattleshipGame();
        userStoryPage.selectPlayWithRobot();
        userStoryPage.clickHoverCell();
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
