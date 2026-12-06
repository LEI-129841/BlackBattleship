package iscteiul.ista.blackbattleship.testsuite_129829.tests;

import iscteiul.ista.blackbattleship.selenide.tests.PapergamesSelenide;
import iscteiul.ista.blackbattleship.testsuite_129829.pages.GameGridPage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class UserStoryTest7 extends PapergamesSelenide {

    @Test
    void testUserStory7() {
        GameGridPage page = browser.page(GameGridPage.class);
        page.startRobotGame(browser, "LEI-129829");
        page.shootAtOpponentGrid(browser);
        assertTrue(page.isHitDisplayed(), "O disparo deve apresentar o resultado no tabuleiro adversário.");
    }
}
