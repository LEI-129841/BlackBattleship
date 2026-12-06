package testsuite_129870.tests;

import testsuite_129870.pages.UserStory8;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class UserStoryTest8 extends PapergamesSelenide {

    @DisplayName("US8 - Usar uma arma especial e confirmar a redução das utilizações")
    @Test
    void testUserStory8() {
        awaitLogin();
        UserStory8 page = browser.page(UserStory8.class);
        page.useSpecialWeapon(browser);
        assertTrue(browser.url().contains("/r/"));
    }
}