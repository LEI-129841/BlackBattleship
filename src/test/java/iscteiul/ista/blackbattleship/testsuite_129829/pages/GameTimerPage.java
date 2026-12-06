package iscteiul.ista.blackbattleship.testsuite_129829.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Condition.visible;

public class GameTimerPage {

    @FindBy(css = "app-player-timer")
    private ElementsCollection playerTimers;

    @FindBy(css = "app-player-timer .chronometer.bg-secondary")
    private SelenideElement activePlayerTimer;

    public boolean isTimerVisible() {
        playerTimers.filterBy(visible).shouldHave(size(2));
        return activePlayerTimer.shouldBe(visible).isDisplayed();
    }
}
