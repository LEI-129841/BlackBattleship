package testsuite_129849.tests;

import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import testsuite_129849.pages.UserStory11;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * Teste de aceitação (Selenide) da User Story 11:
 * "Como jogador, quero poder desistir do jogo (Resign), para terminar uma partida
 * a qualquer momento".
 */
@Feature("Test suite 129849")
class UserStory11SelenideTest extends PapergamesSelenide {

    @Test
    @Story("US11 - Desistir do jogo")
    @DisplayName("US11 - Jogador desiste de um jogo contra o robô")
    void playerCanResignGame() {
        UserStory11 page = browser.page(UserStory11.class);
        page.openHomePage(browser);
        page.openBattleshipPage(browser);
        page.startGameVsRobot(browser);
        page.fireAtFirstCell(browser);
        page.clickResign();

        page.getConfirmationText().shouldHave(exactText("Are you sure you want to continue?"));

        page.confirmResign(browser);

        browser.webdriver().shouldHave(urlContaining("/battleship"));
        page.getPageTitle().shouldHave(exactText("Battleship Online"));
    }
}
