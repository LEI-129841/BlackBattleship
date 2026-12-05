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
 * Testes de aceitação da User Story 18.
 */
public class UserStory18Test {

    private WebDriver driver;
    private UserStory18 page;

    @BeforeEach
    public void setUp() {
        driver = new FirefoxDriver();
        driver.manage().window().setSize(new Dimension(1280, 800));
        page = new UserStory18(driver);
        page.openHomePage();
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("US18 - Navegação na loja, moedas, avatares e emojis")
    public void testShopNavigationAndPurchases() {
        page.openShop();
        page.selectCoins();
        page.returnToShop();
        page.selectAvatars();
        page.buyAvatar();
        page.confirmPurchase();
        page.returnToShop();
        page.selectEmojis();

        assertTrue(page.isEmojisCategoryDisplayed(), "A categoria de emojis deve estar visível.");
    }
}