package iscteiul.ista.blackbattleship.selenide.tests;

import iscteiul.ista.blackbattleship.selenide.pages.UserStory16;
import org.junit.jupiter.api.Test;

class UserStory16SelenideTest extends PapergamesSelenide {
    @Test
    void displaysDailyAndRankaLeaderboards() {
        browser.page(UserStory16.class).verifyRankings(browser);
    }
}
