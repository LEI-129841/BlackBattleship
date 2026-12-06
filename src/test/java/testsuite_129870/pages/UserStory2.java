package testsuite_129870.pages;

import com.codeborne.selenide.SelenideDriver;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;

public class UserStory2 {

    @FindBy(css = ".credit")
    private SelenideElement profileMenu;

    @FindBy(css = ".cdk-focused > .mat-mdc-menu-item-text > span")
    private SelenideElement myAccountOption;

    @FindBy(id = "mat-input-serverApp0")
    private SelenideElement nicknameInput;

    @FindBy(css = ".btn-secondary")
    private SelenideElement updateButton;

    public void updateNickname(SelenideDriver browser, String newNickname) {
        browser.open("/pt-br/");
        profileMenu.shouldBe(visible).click();
        myAccountOption.shouldBe(visible).click();
        nicknameInput.shouldBe(visible).setValue(newNickname);
        updateButton.shouldBe(visible).click();
    }
}