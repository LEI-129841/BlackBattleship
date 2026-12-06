package testsuite_129870.tests;

import testsuite_129870.pages.UserStory9;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class UserStoryTest9 extends PapergamesSelenide {

    @Test
    void testUserStory9() {
        awaitLogin();
        UserStory9 page = browser.page(UserStory9.class);
        page.interactWithGameElements(browser);
        assertTrue(browser.url().contains("/battleship"));
    }
}