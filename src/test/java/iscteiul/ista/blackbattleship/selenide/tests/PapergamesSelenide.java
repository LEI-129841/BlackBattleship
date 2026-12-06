package iscteiul.ista.blackbattleship.selenide.tests;

import java.time.Duration;

import com.codeborne.selenide.SelenideConfig;
import com.codeborne.selenide.SelenideDriver;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.chrome.ChromeOptions;

import static com.codeborne.selenide.Condition.exist;

public abstract class PapergamesSelenide {
    private static final String LISTENER = "allure-papergames-129841";
    protected SelenideDriver browser;

    @BeforeEach
    void configureChrome() {
        ChromeOptions chrome = new ChromeOptions().addArguments("--window-size=1440,1000");
        String profile = System.getProperty("papergames.chrome.profile");
        if (profile != null && !profile.isBlank()) {
            chrome.addArguments("--user-data-dir=" + profile);
        }
        browser = new SelenideDriver(new SelenideConfig()
                .browser("chrome")
                .baseUrl("https://papergames.io")
                .browserCapabilities(chrome)
                .timeout(25_000)
                .screenshots(false)
                .savePageSource(false));
        SelenideLogger.addListener(LISTENER, new AllureSelenide()
                .includeSelenideSteps(true).screenshots(false).savePageSource(false));
    }

    @AfterEach
    void closeChrome() {
        try {
            browser.close();
        } finally {
            SelenideLogger.removeListener(LISTENER);
        }
    }

    protected void awaitLogin() {
        browser.open("/en/battleship");
        long seconds = Long.getLong("papergames.login.seconds", 15L);
        browser.$("a[href='/en/match-history']").should(exist, Duration.ofSeconds(seconds));
    }
}
