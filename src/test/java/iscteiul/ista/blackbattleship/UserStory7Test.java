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
 * Testes de aceitação da User Story 7.
 */
public class UserStory7Test {

    private WebDriver driver;
    private UserStory7 page;

    @BeforeEach
    public void setUp() {
        driver = new FirefoxDriver();
        driver.manage().window().setSize(new Dimension(1280, 800));
        page = new UserStory7(driver);
        page.openHomePage();
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("US7 - Inserção de nome de utilizador e disparo na grelha")
    public void visitorCanEnterUsernameAndShoot() {
        page.enterUsername("LEI-129829");
        page.clickSubmit();
        page.clickTargetSlot();

        assertTrue(page.isTargetSlotDisplayed(), "A célula da grelha deve estar visível.");
    }
}
