package testsuite_129870.tests;

import testsuite_129870.pages.UserStory6;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class UserStoryTest6 extends PapergamesSelenide {

    @Test
    void testUserStory6() {
        awaitLogin();
        UserStory6 page = browser.page(UserStory6.class);
        page.verifyAutomaticShipPlacement(browser);
        assertTrue(browser.url().contains("/battleship"));
    }
}