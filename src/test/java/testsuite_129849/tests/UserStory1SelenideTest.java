package testsuite_129849.tests;

import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import testsuite_129849.pages.UserStory1;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * Teste de aceitação (Selenide) da User Story 1:
 * "Como visitante, quero aceder à página da Batalha Naval sem criar conta,
 * para poder jogar de imediato".
 */
@Feature("Test suite 129849")
class UserStory1SelenideTest extends PapergamesSelenide {

    @Test
    @Story("US1 - Aceder à página da Batalha Naval")
    @DisplayName("US1 - Visitante acede à página da Batalha Naval e vê as opções de jogo")
    void visitorCanOpenBattleshipPage() {
        UserStory1 page = browser.page(UserStory1.class);
        page.openHomePage(browser);
        page.openBattleshipPage(browser);

        browser.webdriver().shouldHave(urlContaining("/battleship"));
        page.getPageTitle().shouldHave(exactText("Battleship Online"));
        page.getPlayWithFriendButton().shouldBe(visible);
        page.getPlayVsRobotButton().shouldBe(visible);
        page.getPlayOnlineButton().shouldBe(visible);
    }
}
