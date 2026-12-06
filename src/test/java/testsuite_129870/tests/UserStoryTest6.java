package testsuite_129870.tests;

import testsuite_129870.pages.UserStory6;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class UserStoryTest6 extends PapergamesSelenide {

    @DisplayName("US6 - Confirmar a colocação automática dos cinco navios")
    @Test
    void testUserStory6() {
        awaitLogin();
        UserStory6 page = browser.page(UserStory6.class);
        page.verifyAutomaticShipPlacement(browser);
    }
}