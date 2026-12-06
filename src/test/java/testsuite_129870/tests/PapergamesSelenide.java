package testsuite_129870.tests;

import java.time.Duration;

import com.codeborne.selenide.SelenideConfig;
import com.codeborne.selenide.SelenideDriver;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.chrome.ChromeOptions;

import java.nio.file.Files;
import java.nio.file.Path;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.visible;

abstract class PapergamesSelenide {
    private static final String LISTENER = "allure-papergames-129870";
    protected SelenideDriver browser;

    @BeforeEach
    void configureChrome() {
        ChromeOptions chrome = new ChromeOptions().addArguments("--window-size=1440,1000");
        String profile = chromeProfile();
        if (profile != null) {
            chrome.addArguments("--user-data-dir=" + profile);
        }
        String profileDirectory = System.getProperty("papergames.chrome.profile.directory");
        if (profileDirectory != null && !profileDirectory.isBlank()) {
            chrome.addArguments("--profile-directory=" + profileDirectory);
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
        Assumptions.assumeTrue(chromeProfile() != null,
                "Create an authenticated Chrome profile at ~/ChromeProfiles/papergames-129870 or set -Dpapergames.chrome.profile.");
        browser.open("/pt-br/");
        long seconds = Long.getLong("papergames.login.seconds", 120L);
        browser.$(".fc-choice-dialog").should(disappear, Duration.ofSeconds(seconds));
        browser.$(".credit").shouldBe(visible, Duration.ofSeconds(seconds));
    }

    private String chromeProfile() {
        String configuredProfile = System.getProperty("papergames.chrome.profile");
        if (configuredProfile != null && !configuredProfile.isBlank()) {
            return configuredProfile;
        }
        Path defaultProfile = Path.of(System.getProperty("user.home"),
                "ChromeProfiles", "papergames-129870");
        return Files.isDirectory(defaultProfile) ? defaultProfile.toString() : null;
    }
}