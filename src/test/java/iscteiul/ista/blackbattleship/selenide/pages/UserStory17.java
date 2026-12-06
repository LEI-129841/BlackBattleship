package iscteiul.ista.blackbattleship.selenide.pages;

import com.codeborne.selenide.SelenideDriver;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import org.openqa.selenium.By;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;

public class UserStory17 {
    private static final By HISTORY_STATE = By.xpath(
            "//main//tr[contains(@class,'mat-mdc-row')] | //main//p[contains(.,\"haven't played any games with us\")]");

    @FindBy(css = "main h1")
    private SelenideElement heading;

    /** Waits for either played matches or the explicit empty-state message. */
    public void openHistory(SelenideDriver browser) {
        browser.open("/en/match-history?gameType=Battleships");
        browser.$$(HISTORY_STATE).filterBy(visible).first().shouldBe(visible);
        heading.shouldHave(exactText("History"));
    }
}
