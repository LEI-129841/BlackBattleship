package iscteiul.ista.blackbattleship.selenium;

import java.net.URI;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Tournament creation and sharing in an authenticated session. */
public class UserStory14 {
    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(id = "tf-name")
    private WebElement name;

    @FindBy(css = "input[type=radio][value=Battleships]")
    private WebElement battleship;

    @FindBy(css = "button.tf__cta-btn")
    private WebElement create;

    @FindBy(css = ".copy-text > span")
    private WebElement shareAddress;

    @FindBy(xpath = "//button[normalize-space(.)='Go to tournament']")
    private WebElement openTournament;

    /** @param driver authenticated browser session */
    public UserStory14(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(25));
        PageFactory.initElements(driver, this);
    }

    /** Opens the tournament form with Battleship preselected. */
    public void open() {
        driver.get("https://papergames.io/en/t/create-tournament?game=Battleships");
        wait.until(ExpectedConditions.visibilityOf(name));
    }

    /** @return whether the Battleship radio option is selected */
    public boolean isBattleshipSelected() {
        return battleship.isSelected();
    }

    /**
     * Submits the private tournament and waits for its share address.
     * @param tournamentName name to display to participants
     * @return the share address displayed by Papergames
     */
    public String create(String tournamentName) {
        name.sendKeys(tournamentName);
        wait.until(ExpectedConditions.elementToBeClickable(create)).click();
        return wait.until(ExpectedConditions.visibilityOf(shareAddress)).getText();
    }

    /**
     * Opens the tournament from the share dialog.
     * @param expectedAddress the displayed share link
     * @return heading of the opened tournament
     */
    public String openCreatedTournament(URI expectedAddress) {
        wait.until(ExpectedConditions.elementToBeClickable(openTournament)).click();
        wait.until(browser -> expectedAddress.getPath().equals(URI.create(browser.getCurrentUrl()).getPath()));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("main h1"))).getText();
    }
}
