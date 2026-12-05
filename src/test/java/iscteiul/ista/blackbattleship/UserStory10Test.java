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
 * Testes de aceitação da User Story 10.
 */
public class UserStory10Test {

    private WebDriver driver;
    private UserStory10 page;

    @BeforeEach
    public void setUp() {
        driver = new FirefoxDriver();
        driver.manage().window().setSize(new Dimension(1280, 800));
        page = new UserStory10(driver);
        page.openHomePage();
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("US10 - Seleção de nível e verificação do temporizador")
    public void testLevelAndTimer() {
        page.clickLevelButton();
        page.clickTimerPosition();
        page.clickTimerText();

        assertTrue(page.isTimerTextDisplayed(), "O temporizador deve estar visível.");
    }
}