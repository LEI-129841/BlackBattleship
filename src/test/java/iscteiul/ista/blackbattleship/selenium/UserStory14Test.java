package iscteiul.ista.blackbattleship.selenium;

import java.net.URI;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** US14: creates a private Battleship tournament and verifies its share link. */
class UserStory14Test {
    /** The share link must identify the tournament that was just created. */
    @Test
    void createsAndSharesPrivateTournament() {
        ChromeDriver driver = PapergamesChrome.start();
        try {
            PapergamesChrome.awaitLogin(driver);
            UserStory14 page = new UserStory14(driver);
            page.open();
            assertTrue(page.isBattleshipSelected());
            String name = "LEI-129841 - " + UUID.randomUUID().toString().substring(0, 8);
            URI shareAddress = URI.create(page.create(name));
            assertEquals("https", shareAddress.getScheme());
            assertEquals("papergames.io", shareAddress.getHost());
            assertTrue(shareAddress.getPath().matches("/en/t/[A-Za-z0-9_-]+"));
            assertNotEquals("/en/t/create-tournament", shareAddress.getPath());
            assertEquals(name, page.openCreatedTournament(shareAddress));
            assertEquals(shareAddress.getPath(), URI.create(driver.getCurrentUrl()).getPath());
        } finally {
            driver.quit();
        }
    }
}
