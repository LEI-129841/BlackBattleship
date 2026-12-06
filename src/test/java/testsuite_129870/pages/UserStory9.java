package testsuite_129870.pages;

import testsuite_129870.TestStep;
import com.codeborne.selenide.SelenideDriver;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.cssClass;
import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;

public class UserStory9 {

    @FindBy(css = ".game-item:nth-child(1) .img-fluid")
    private SelenideElement battleshipGame;

    @FindBy(css = ".w-100:nth-child(2) > .btn")
    private SelenideElement playWithRobot;

    @FindBy(css = "#player_weapons button:nth-child(2)")
    private SelenideElement specialWeapon;

    public void interactWithGameElements(SelenideDriver browser) {
        browser.open("/pt-br/");
        TestStep.showCaption(browser, "US9 — abrir Batalha Naval");
        TestStep.pauseForViewing();
        TestStep.showCaption(browser, "US9 — iniciar um jogo contra o robô");
        battleshipGame.shouldBe(visible).click();
        TestStep.pauseForViewing();
        playWithRobot.shouldBe(visible).click();
        TestStep.pauseForViewing();
        browser.$("#battleships").shouldBe(visible);
        TestStep.showCaption(browser, "US9 — verificar a seleção de uma arma especial");
        specialWeapon.shouldBe(visible, enabled).click();
        specialWeapon.shouldHave(cssClass("is-selected"));
        TestStep.pauseForViewing();
    }
}