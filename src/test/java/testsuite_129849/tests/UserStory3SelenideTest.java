package testsuite_129849.tests;

import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import testsuite_129849.pages.UserStory3;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * Teste de aceitação (Selenide) da User Story 3:
 * "Como jogador, quero jogar contra o robô, para poder jogar a qualquer hora
 * sem adversário humano".
 */
@Feature("Test suite 129849")
class UserStory3SelenideTest extends PapergamesSelenide {

    @Test
    @Story("US3 - Jogar contra o robô")
    @DisplayName("US3 - Jogador inicia um jogo contra o robô")
    void playerCanStartGameAgainstRobot() {
        UserStory3 page = browser.page(UserStory3.class);
        page.openHomePage(browser);
        page.openBattleshipPage(browser);
        page.startGameVsRobot(browser);

        browser.webdriver().shouldHave(urlContaining("/r/"));
        page.getOpponentName().shouldHave(exactText("Paper Man"));
        page.getOwnBoardHeader().shouldHave(exactText("Your boats"));
    }
}
