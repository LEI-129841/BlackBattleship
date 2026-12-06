package iscteiul.ista.blackbattleship.testsuite_129829.tests;

import iscteiul.ista.blackbattleship.testsuite_129829.pages.GameTimerPage;
import iscteiul.ista.blackbattleship.testsuite_129829.pages.GameGridPage;
import org.junit.jupiter.api.Test;
import iscteiul.ista.blackbattleship.selenide.tests.PapergamesSelenide;

import static org.junit.jupiter.api.Assertions.assertTrue;

class UserStoryTest10 extends PapergamesSelenide {

    @Test
    void testUserStory10() {
        browser.page(GameGridPage.class).startRobotGame(browser, "LEI-129829");
        GameTimerPage page = browser.page(GameTimerPage.class);
        assertTrue(page.isTimerVisible());
    }
}
