package iscteiul.ista.blackbattleship.selenide.pages;

import com.codeborne.selenide.SelenideDriver;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import java.net.URI;

import static com.codeborne.selenide.Condition.selected;
import static com.codeborne.selenide.Condition.visible;

public class UserStory14 {
    @FindBy(id = "tf-name")
    private SelenideElement tournamentName;
    @FindBy(css = "input[type=radio][value=Battleships]")
    private SelenideElement battleship;
    @FindBy(css = "button.tf__cta-btn")
    private SelenideElement create;
    @FindBy(css = ".copy-text > span")
    private SelenideElement address;
    @FindBy(xpath = "//button[normalize-space(.)='Go to tournament']")
    private SelenideElement goToTournament;
    @FindBy(css = "main h1")
    private SelenideElement heading;

    /** Creates a private Battleship tournament and reads its displayed share link. */
    public URI createTournament(SelenideDriver browser, String name) {
        browser.open("/en/t/create-tournament?game=Battleships");
        battleship.shouldBe(selected);
        tournamentName.setValue(name);
        create.click();
        return URI.create(address.shouldBe(visible).text());
    }

    /** Opens the newly created tournament and returns its title. */
    public String openCreatedTournament(SelenideDriver browser, URI shareAddress) {
        goToTournament.click();
        browser.Wait().until(driver ->
                shareAddress.getPath().equals(URI.create(driver.getCurrentUrl()).getPath()));
        return heading.shouldBe(visible).text();
    }
}
