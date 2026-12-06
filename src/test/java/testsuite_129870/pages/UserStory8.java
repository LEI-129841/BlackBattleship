package testsuite_129870.pages;

import com.codeborne.selenide.SelenideDriver;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;

public class UserStory8 {

    @FindBy(css = ".game-item:nth-child(1) .img-fluid")
    private SelenideElement battleshipGame;

    @FindBy(css = ".w-100:nth-child(2) > .btn .flex-grow-1")
    private SelenideElement playWithRobot;

    @FindBy(css = ".weapon-button:nth-child(2) > img")
    private SelenideElement specialWeapon;

    @FindBy(css = ".cell-4-4 .circle")
    private SelenideElement targetCell;

    public void useSpecialWeapon(SelenideDriver browser) {
        browser.open("/pt-br/");
        battleshipGame.shouldBe(visible).click();
        playWithRobot.shouldBe(visible).click();
        specialWeapon.shouldBe(visible).click();
        targetCell.shouldBe(visible).click();
    }
}