package testsuite_129870.tests;

import testsuite_129870.pages.UserStory8;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class UserStoryTest8 extends PapergamesSelenide {

    @Test
    void testUserStory8() {
        awaitLogin();
        UserStory8 page = browser.page(UserStory8.class);
        page.useSpecialWeapon(browser);
        assertTrue(browser.url().contains("/battleship"));
    }
}