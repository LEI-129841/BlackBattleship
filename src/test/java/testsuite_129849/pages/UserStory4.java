package testsuite_129849.pages;

import com.codeborne.selenide.SelenideDriver;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;

/**
 * Page Object (Selenide + Page Factory) da User Story 4:
 * "Como jogador, quero criar um link de jogo para um amigo, para jogarmos juntos sem registo".
 */
public class UserStory4 extends PapergamesPage {

    /** Botão "Play with a friend" da página da Batalha Naval. */
    @FindBy(xpath = "//button[contains(.,'Play with a friend')]")
    private SelenideElement playWithFriendButton;

    /** Campo que mostra o link de convite gerado. */
    @FindBy(css = ".copy-text > span")
    private SelenideElement inviteLink;

    /** Texto "Share this link with a friend" (pode estar escondido pelo layout). */
    @FindBy(xpath = "//*[normalize-space(text())='Share this link with a friend']")
    private SelenideElement shareText;

    /**
     * Cria um jogo com um amigo e espera que a sala de convite carregue.
     *
     * @param browser instância do Selenide usada no teste
     */
    public void createGameWithFriend(SelenideDriver browser) {
        playWithFriendButton.shouldBe(visible).click();
        enterNicknameIfAsked(browser);
        inviteLink.shouldBe(visible);
    }

    /** @return o link de convite */
    public SelenideElement getInviteLink() {
        return inviteLink;
    }

    /** @return o texto que convida a partilhar o link */
    public SelenideElement getShareText() {
        return shareText;
    }
}
