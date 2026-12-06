package testsuite_129849.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

/**
 * Page Object (Selenide + Page Factory) da User Story 1:
 * "Como visitante, quero aceder à página da Batalha Naval sem criar conta,
 * para poder jogar de imediato".
 */
public class UserStory1 extends PapergamesPage {

    /** Título da página da Batalha Naval ("Battleship Online"). */
    @FindBy(css = ".h3")
    private SelenideElement pageTitle;

    /** Botão "Play with a friend". */
    @FindBy(xpath = "//button[contains(.,'Play with a friend')]")
    private SelenideElement playWithFriendButton;

    /** Botão "Play vs robot". */
    @FindBy(xpath = "//button[contains(.,'Play vs robot')]")
    private SelenideElement playVsRobotButton;

    /** Botão "Play online". */
    @FindBy(xpath = "//button[contains(.,'Play online')]")
    private SelenideElement playOnlineButton;

    /** @return o título da página */
    public SelenideElement getPageTitle() {
        return pageTitle;
    }

    /** @return o botão "Play with a friend" */
    public SelenideElement getPlayWithFriendButton() {
        return playWithFriendButton;
    }

    /** @return o botão "Play vs robot" */
    public SelenideElement getPlayVsRobotButton() {
        return playVsRobotButton;
    }

    /** @return o botão "Play online" */
    public SelenideElement getPlayOnlineButton() {
        return playOnlineButton;
    }
}
