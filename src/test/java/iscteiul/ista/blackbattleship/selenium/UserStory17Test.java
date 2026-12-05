package iscteiul.ista.blackbattleship.selenium;

import java.net.URI;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** US17: consults the authenticated player's Battleship match history. */
class UserStory17Test {
    /** Verifies the Battleships filter and either match rows or the explicit empty state. */
    @Test
    void opensFilteredMatchHistory() {
        ChromeDriver driver = PapergamesChrome.start();
        try {
            PapergamesChrome.awaitLogin(driver);
            UserStory17 page = new UserStory17(driver);
            assertEquals("History", page.openBattleshipHistory());
            assertEquals("gameType=Battleships", URI.create(driver.getCurrentUrl()).getQuery());
            assertTrue(page.visibleMatches() > 0 || page.showsEmptyState());
        } finally {
            driver.quit();
        }
    }
}
