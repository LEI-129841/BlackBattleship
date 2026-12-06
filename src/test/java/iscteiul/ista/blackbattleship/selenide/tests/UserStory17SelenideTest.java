package iscteiul.ista.blackbattleship.selenide.tests;

import iscteiul.ista.blackbattleship.selenide.pages.UserStory17;
import org.junit.jupiter.api.Test;

import java.net.URI;

import static org.junit.jupiter.api.Assertions.assertEquals;

class UserStory17SelenideTest extends PapergamesSelenide {
    @Test
    void opensFilteredMatchHistory() {
        awaitLogin();
        browser.page(UserStory17.class).openHistory(browser);
        assertEquals("gameType=Battleships", URI.create(browser.url()).getQuery());
    }
}
