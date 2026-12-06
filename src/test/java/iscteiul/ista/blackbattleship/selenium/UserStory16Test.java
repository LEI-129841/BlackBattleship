package iscteiul.ista.blackbattleship.selenium;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** US16: a visitor can see the daily leaderboard and the RANKA scores. */
class UserStory16Test {
    /** Checks both rankings without depending on individual players or scores. */
    @Test
    void displaysDailyAndRankaLeaderboards() {
        ChromeOptions options = new ChromeOptions().addArguments("--headless=new", "--window-size=1440,1000");
        ChromeDriver driver = new ChromeDriver(options);
        try {
            UserStory16 page = new UserStory16(driver);
            page.open();
            assertTrue(page.dailyCountdown().replaceAll("\\s", "").matches("\\d{2}:\\d{2}:\\d{2}"));
            assertTrue(page.dailyLeadingRow().startsWith("1."));
            assertEquals("Score", page.rankaScoreHeader());
            assertTrue(page.rankaLeadingScore().matches("\\d+"));
        } finally {
            driver.quit();
        }
    }
}
