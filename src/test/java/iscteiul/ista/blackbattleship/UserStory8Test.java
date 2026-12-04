package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Testes de aceitação (caixa-preta) da UserStoryTest8.
 */
public class UserStory8Test {

    private WebDriver driver;
    private UserStory8 userStoryPage;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1280, 800));
        userStoryPage = new UserStory8(driver);
        userStoryPage.openHomePage();
    }

    @Test
    @DisplayName("US8 - Disparo de arma especial (míssil grande)")
    public void testUserStory8() {
        userStoryPage.selectBattleshipGame();
        userStoryPage.selectPlayWithRobot();
        userStoryPage.selectSpecialWeapon();
        userStoryPage.clickTargetCell();
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}