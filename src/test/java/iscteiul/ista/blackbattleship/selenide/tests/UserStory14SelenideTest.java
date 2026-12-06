package iscteiul.ista.blackbattleship.selenide.tests;

import iscteiul.ista.blackbattleship.selenide.pages.UserStory14;
import org.junit.jupiter.api.Test;

import java.net.URI;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UserStory14SelenideTest extends PapergamesSelenide {
    @Test
    void createsAndSharesPrivateTournament() {
        awaitLogin();
        UserStory14 page = browser.page(UserStory14.class);
        String name = "LEI-129841 - " + UUID.randomUUID().toString().substring(0, 8);
        URI address = page.createTournament(browser, name);
        assertEquals("https", address.getScheme());
        assertEquals("papergames.io", address.getHost());
        assertTrue(address.getPath().matches("/en/t/[A-Za-z0-9_-]+"));
        assertNotEquals("/en/t/create-tournament", address.getPath());
        assertEquals(name, page.openCreatedTournament(browser, address));
    }
}
