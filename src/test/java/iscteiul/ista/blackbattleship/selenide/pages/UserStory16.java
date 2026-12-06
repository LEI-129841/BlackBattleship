package iscteiul.ista.blackbattleship.selenide.pages;

import com.codeborne.selenide.SelenideDriver;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.matchText;

public class UserStory16 {
    @FindBy(css = "main countdown")
    private SelenideElement countdown;
    @FindBy(css = "main app-tournament-leaderboard tr[app-tournament-leaderboard-player]")
    private SelenideElement dailyLeader;
    @FindBy(css = "main app-ranka-leaderboard th:last-child")
    private SelenideElement rankaScoreHeader;
    @FindBy(css = "main app-ranka-leaderboard tr[appprofileopener] td:last-child")
    private SelenideElement rankaLeadingScore;

    /** Checks the countdown and both public rankings without fixing the scores. */
    public void verifyRankings(SelenideDriver browser) {
        browser.open("/en/battleship");
        countdown.shouldHave(matchText("\\d{2}\\s*:\\s*\\d{2}\\s*:\\s*\\d{2}"));
        dailyLeader.shouldHave(matchText("^1\\."));
        rankaScoreHeader.shouldHave(exactText("Score"));
        rankaLeadingScore.shouldHave(matchText("^\\d+$"));
    }
}
