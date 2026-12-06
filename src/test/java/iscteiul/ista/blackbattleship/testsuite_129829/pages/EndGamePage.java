package iscteiul.ista.blackbattleship.testsuite_129829.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;

public class EndGamePage {

    @FindBy(css = ".scrollable-flex")
    private SelenideElement statsPanel;

    @FindBy(css = "app-re-match")
    private SelenideElement playAgainOption;

    @FindBy(css = ".scrollable-flex .mt-3.text-center")
    private SelenideElement leaveRoomOption;

    public boolean areStatsDisplayed() {
        return statsPanel.shouldBe(visible).text().contains("Level");
    }

    public boolean isPlayAgainAvailable() {
        return playAgainOption.shouldBe(visible).text().contains("Play again");
    }

    public boolean isLeaveRoomAvailable() {
        return leaveRoomOption.shouldBe(visible).text().contains("Leave room");
    }

    public void clickPlayAgain() {
        playAgainOption.shouldBe(visible).click();
    }

    public void clickLeaveRoom() {
        leaveRoomOption.shouldBe(visible).click();
    }
}
