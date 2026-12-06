package iscteiul.ista.blackbattleship.selenide.tests;

import iscteiul.ista.blackbattleship.selenide.pages.UserStory15;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UserStory15SelenideTest extends PapergamesSelenide {
    @Test
    void opensDailyTournamentFromSeeAll() {
        String title = browser.page(UserStory15.class).openDailyTournament(browser);
        assertTrue(title.matches("Battleships - \\d{4}-\\d{2}-\\d{2}"), title);
    }

    @Test
    void listsPersonalTournaments() {
        awaitLogin();
        assertEquals("My tournaments", browser.page(UserStory15.class).openPersonalTournaments(browser));
    }
}
