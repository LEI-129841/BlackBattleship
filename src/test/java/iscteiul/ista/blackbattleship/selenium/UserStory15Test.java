package iscteiul.ista.blackbattleship.selenium;

import java.net.URI;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** US15: consults the daily tournament and the personal tournaments list. */
class UserStory15Test {
    /** Checks access and content in the daily tournament. */
    @Test
    void opensDailyTournamentFromSeeAll() {
        ChromeDriver driver = PapergamesChrome.start();
        try {
            String title = new UserStory15(driver).openDailyTournament();
            assertTrue(title.matches("Battleships - \\d{4}-\\d{2}-\\d{2}"), title);
        } finally {
            driver.quit();
        }
    }

    /** Accepts a populated list or the explicit empty state. */
    @Test
    void listsPersonalTournaments() {
        ChromeDriver driver = PapergamesChrome.start();
        try {
            PapergamesChrome.awaitLogin(driver);
            UserStory15 page = new UserStory15(driver);
            assertEquals("My tournaments", page.openPersonalTournaments());
            for (String link : page.personalTournamentLinks()) {
                assertTrue(URI.create(link).getPath().matches("/en/t/[A-Za-z0-9_-]+"), link);
            }
        } finally {
            driver.quit();
        }
    }
}
