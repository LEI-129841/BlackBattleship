package testsuite_129870.tests;

import testsuite_129870.pages.UserStory2;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class UserStoryTest2 extends PapergamesSelenide {

    @DisplayName("US2 - Atualizar o nickname da conta")
    @Test
    void testUserStory2() {
        awaitLogin();
        UserStory2 page = browser.page(UserStory2.class);
        page.updateNickname(browser, "Lei_129870");
        assertTrue(browser.url().contains("/pt-br/"));
    }
}