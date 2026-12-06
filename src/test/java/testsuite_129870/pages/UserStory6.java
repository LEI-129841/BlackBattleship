package testsuite_129870.pages;

import testsuite_129870.TestStep;
import com.codeborne.selenide.SelenideDriver;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.CollectionCondition.size;

public class UserStory6 {

    @FindBy(css = ".game-item:nth-child(1) .img-fluid")
    private SelenideElement battleshipGame;

    @FindBy(css = ".w-100:nth-child(2) > .btn")
    private SelenideElement playWithRobot;

    public void verifyAutomaticShipPlacement(SelenideDriver browser) {
        browser.open("/pt-br/");
        TestStep.showCaption(browser, "US6 — abrir Batalha Naval");
        TestStep.pauseForViewing();
        TestStep.showCaption(browser, "US6 — iniciar um jogo contra o robô");
        battleshipGame.shouldBe(visible).click();
        TestStep.pauseForViewing();
        playWithRobot.shouldBe(visible).click();
        TestStep.pauseForViewing();
        TestStep.showCaption(browser, "US6 — confirmar a colocação automática dos 5 navios");
        browser.$$("#battleships .current-player .ship-cell").shouldHave(size(17));
        TestStep.pauseForViewing();
    }
}