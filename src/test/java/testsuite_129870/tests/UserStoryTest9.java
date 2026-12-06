package testsuite_129870.tests;

import testsuite_129870.pages.UserStory9;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class UserStoryTest9 extends PapergamesSelenide {

    @DisplayName("US9 - Selecionar uma arma especial durante a partida (não valida presentes)")
    @Test
    void testUserStory9() {
        awaitLogin();
        UserStory9 page = browser.page(UserStory9.class);
        page.interactWithGameElements(browser);
        assertTrue(browser.url().contains("/r/"));
    }
}