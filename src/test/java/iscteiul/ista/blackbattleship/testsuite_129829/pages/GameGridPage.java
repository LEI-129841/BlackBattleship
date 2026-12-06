package iscteiul.ista.blackbattleship.testsuite_129829.pages;

import com.codeborne.selenide.SelenideDriver;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;

public class GameGridPage {

    private static final String OPPONENT_CELLS =
            "#battleships .opponent:not(.disable) table.table-board td:not(:has(svg[class*='hit']))";
    private static final String PLAYER_TURN = ".chronometer.bg-secondary";

    @FindBy(css = "#battleships .opponent td svg[class*='hit']")
    private SelenideElement shotResult;

    public void shootAtOpponentGrid(SelenideDriver browser) {
        browser.$(OPPONENT_CELLS).shouldBe(visible).click();
    }

    public boolean isHitDisplayed() {
        return shotResult.is(visible, Duration.ofSeconds(10));
    }

    public void startRobotGame(SelenideDriver browser, String nickname) {
        browser.open("/en/battleship");
        browser.$$("button").findBy(text("Play vs robot")).shouldBe(visible).click();
        browser.$(".input-xl").shouldBe(visible).setValue(nickname);
        browser.$("button[type='submit']").shouldBe(visible).click();
        browser.$("#battleships .opponent table.table-board td").shouldBe(visible);
        dismissConsent(browser);
    }

    public void playRobotMatchToEnd(SelenideDriver browser) throws InterruptedException {
        long deadline = System.nanoTime() + Duration.ofMinutes(3).toNanos();
        while (!browser.$("app-re-match").exists() && System.nanoTime() < deadline) {
            dismissConsent(browser);
            if (!browser.$$("app-player-timer").first().$(PLAYER_TURN).exists()) {
                Thread.sleep(250);
                continue;
            }

            SelenideElement cell = browser.$(OPPONENT_CELLS);
            if (cell.exists()) {
                cell.click();
            } else {
                Thread.sleep(250);
            }
        }

        browser.$("app-re-match").shouldBe(visible, Duration.ofSeconds(10));
    }

    private void dismissConsent(SelenideDriver browser) {
        SelenideElement consent = browser.$$("button").findBy(text("Do not consent"));
        if (consent.is(visible, Duration.ofMillis(500))) {
            consent.click();
        }
    }
}
