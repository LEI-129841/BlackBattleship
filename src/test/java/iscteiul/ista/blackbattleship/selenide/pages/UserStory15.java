package iscteiul.ista.blackbattleship.selenide.pages;

import com.codeborne.selenide.SelenideDriver;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import java.net.URI;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;

import static com.codeborne.selenide.Condition.visible;

public class UserStory15 {
    private static final By PERSONAL_STATE = By.xpath(
            "//main//tr[contains(@class,'mat-mdc-row')] | //main//p[contains(.,\"You don't have any tournaments yet\")]");
    private static final By CONSENT = By.xpath("//button[normalize-space(.)='Do not consent']");

    @FindBy(linkText = "See all")
    private SelenideElement seeAll;
    @FindBy(css = "main h1")
    private SelenideElement heading;
    @FindBy(css = "main app-tournament-leaderboard tr[app-tournament-leaderboard-player]")
    private SelenideElement dailyEntry;

    /** Follows See all and waits for the daily tournament's leaderboard. */
    public String openDailyTournament(SelenideDriver browser) {
        browser.open("/en/battleship");
        SelenideElement consent = browser.$(CONSENT);
        if (consent.is(visible, Duration.ofSeconds(2))) {
            consent.click();
        }
        try {
            seeAll.click();
        } catch (ElementClickInterceptedException blocked) {
            consent.shouldBe(visible).click();
            seeAll.click();
        }
        dailyEntry.shouldBe(visible);
        return heading.shouldBe(visible).text();
    }

    /** Validates links in the personal list and returns its heading. */
    public String openPersonalTournaments(SelenideDriver browser) {
        browser.open("/en/t/my-tournaments");
        browser.$$(PERSONAL_STATE).filterBy(visible).first().shouldBe(visible);
        browser.$$("main table tr.mat-mdc-row a.stretched-link").forEach(link -> {
            String address = link.attr("href");
            if (address == null || !URI.create(address).getPath().matches("/en/t/[A-Za-z0-9_-]+")) {
                throw new AssertionError("Invalid personal tournament address");
            }
        });
        return heading.shouldBe(visible).text();
    }
}
