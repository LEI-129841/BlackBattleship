package testsuite_129870.pages;

import testsuite_129870.TestStep;
import com.codeborne.selenide.SelenideDriver;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.cssClass;
import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;

public class UserStory8 {

    @FindBy(css = ".game-item:nth-child(1) .img-fluid")
    private SelenideElement battleshipGame;

    @FindBy(css = ".w-100:nth-child(2) > .btn")
    private SelenideElement playWithRobot;

    @FindBy(css = "#player_weapons button:nth-child(2)")
    private SelenideElement specialWeapon;

    @FindBy(css = "#battleships .opponent:not(.disable) td.cell-4-4")
    private SelenideElement targetCell;

    public void useSpecialWeapon(SelenideDriver browser) {
        browser.open("/pt-br/");
        TestStep.showCaption(browser, "US8 — abrir Batalha Naval");
        TestStep.pauseForViewing();
        TestStep.showCaption(browser, "US8 — iniciar um jogo contra o robô");
        battleshipGame.shouldBe(visible).click();
        TestStep.pauseForViewing();
        playWithRobot.shouldBe(visible).click();
        TestStep.pauseForViewing();
        browser.$("#battleships").shouldBe(visible);
        TestStep.showCaption(browser, "US8 — selecionar a arma especial");
        specialWeapon.shouldBe(visible, enabled);
        int usesBefore = Integer.parseInt(specialWeapon.$(".badge").getText());
        specialWeapon.click();
        specialWeapon.shouldHave(cssClass("is-selected"));
        TestStep.pauseForViewing();
        TestStep.showCaption(browser, "US8 — disparar e verificar o contador de utilizações");
        targetCell.shouldBe(visible).click();
        TestStep.pauseForViewing();
        specialWeapon.$(".badge").shouldHave(text(Integer.toString(usesBefore - 1)));
        TestStep.pauseForViewing();
    }
}