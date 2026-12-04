package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Testes de aceitação (caixa-preta) da UserStoryTest9.
 */
public class UserStory9Test {

    private WebDriver driver;
    private UserStory9 userStoryPage;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1280, 800));
        userStoryPage = new UserStory9(driver);
        userStoryPage.openHomePage();
    }

    @Test
    @DisplayName("US9 - Interações avançadas e ícone interativo")
    public void testUserStory9() {
        userStoryPage.selectBattleshipGame();
        userStoryPage.selectPlayWithRobot();
        userStoryPage.clickTarget();
        userStoryPage.clickHoverCell();
        userStoryPage.clickQuestionIcon();
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}