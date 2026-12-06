package iscteiul.ista.blackbattleship.testsuite_129829.tests;

import iscteiul.ista.blackbattleship.selenide.tests.PapergamesSelenide;
import iscteiul.ista.blackbattleship.testsuite_129829.pages.EndGamePage;
import iscteiul.ista.blackbattleship.testsuite_129829.pages.GameGridPage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class UserStoryTest12 extends PapergamesSelenide {

    @Test
    void testUserStory12() throws InterruptedException {
        GameGridPage game = browser.page(GameGridPage.class);
        game.startRobotGame(browser, "LEI-129829");
        game.playRobotMatchToEnd(browser);

        EndGamePage page = browser.page(EndGamePage.class);
        assertTrue(page.areStatsDisplayed());
        assertTrue(page.isPlayAgainAvailable());
        assertTrue(page.isLeaveRoomAvailable());
    }
}
