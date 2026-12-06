package iscteiul.ista.blackbattleship.selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Starts a dedicated Chrome profile so an operator can sign in through the site. */
final class PapergamesChrome {
    private static final String HOME = "https://papergames.io/en/battleship";
    private static final By HISTORY = By.cssSelector("a[href='/en/match-history']");

    private PapergamesChrome() {}

    static ChromeDriver start() {
        ChromeOptions options = new ChromeOptions().addArguments("--window-size=1440,1000");
        String profile = System.getProperty("papergames.chrome.profile");
        if (profile != null && !profile.isBlank()) {
            options.addArguments("--user-data-dir=" + profile);
        }
        return new ChromeDriver(options);
    }

    static void awaitLogin(ChromeDriver driver) {
        driver.get(HOME);
        long seconds = Long.getLong("papergames.login.seconds", 15L);
        new WebDriverWait(driver, Duration.ofSeconds(seconds))
                .withMessage("Sign in to Papergames in the Chrome test profile before the timeout")
                .until(ExpectedConditions.presenceOfElementLocated(HISTORY));
    }
}
