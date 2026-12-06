package testsuite_129849.tests;

import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import testsuite_129849.pages.UserStory4;

import static com.codeborne.selenide.Condition.attributeMatching;
import static com.codeborne.selenide.Condition.empty;
import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.visible;

/**
 * Teste de aceitação (Selenide) da User Story 4:
 * "Como jogador, quero criar um link de jogo para um amigo, para jogarmos juntos sem registo".
 */
@Feature("Test suite 129849")
class UserStory4SelenideTest extends PapergamesSelenide {

    @Test
    @Story("US4 - Criar link de jogo para um amigo")
    @DisplayName("US4 - Jogador cria um link de convite para jogar com um amigo")
    void playerCanCreateInviteLink() {
        UserStory4 page = browser.page(UserStory4.class);
        page.openHomePage(browser);
        page.openBattleshipPage(browser);
        page.createGameWithFriend(browser);

        page.getInviteLink().shouldBe(visible).shouldNotBe(empty);
        page.getShareText().should(exist)
                .shouldHave(attributeMatching("textContent", "\\s*Share this link with a friend\\s*"));
    }
}
