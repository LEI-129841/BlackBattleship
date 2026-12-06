package iscteiul.ista.blackbattleship.testsuite_129829.tests;

import iscteiul.ista.blackbattleship.selenide.tests.PapergamesSelenide;
import iscteiul.ista.blackbattleship.testsuite_129829.pages.ShopPage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class UserStoryTest18 extends PapergamesSelenide {

    @Test
    void testUserStory18() {

        ShopPage page = browser.page(ShopPage.class);
        page.openShop(browser);
        assertTrue(browser.url().contains("/en/shop"));
        assertTrue(page.areAllCategoriesDisplayed());
    }
}
