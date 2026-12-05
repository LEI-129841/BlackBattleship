package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes de aceitação da User Story 12.
 */
public class UserStory12Test {

    private WebDriver driver;
    private UserStory12 page;

    @BeforeEach
    public void setUp() {
        driver = new FirefoxDriver();
        driver.manage().window().setSize(new Dimension(1280, 800));
        page = new UserStory12(driver);
        page.openHomePage();
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("US12 - Fluxo pós-jogo, recompensas e reinício")
    public void testPostGameFlow() {
        page.clickLevelButton();
        page.clickRewardSection();
        page.clickPlayAgain();
        page.clickLeave();

        assertTrue(page.isLeaveButtonDisplayed(), "O botão de saída deve estar acessível.");
    }
}