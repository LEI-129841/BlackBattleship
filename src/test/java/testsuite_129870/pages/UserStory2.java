package testsuite_129870.pages;

import testsuite_129870.TestStep;
import com.codeborne.selenide.SelenideDriver;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;

public class UserStory2 {

    @FindBy(css = ".credit")
    private SelenideElement profileMenu;

    @FindBy(css = "a[routerlink='/account']")
    private SelenideElement myAccountOption;

    @FindBy(id = "mat-input-serverApp0")
    private SelenideElement nicknameInput;

    @FindBy(css = ".btn-secondary")
    private SelenideElement updateButton;

    public void updateNickname(SelenideDriver browser, String newNickname) {
        browser.open("/pt-br/");
        TestStep.showCaption(browser, "US2 — abrir a página inicial");
        TestStep.pauseForViewing();
        TestStep.showCaption(browser, "US2 — abrir o menu do perfil");
        profileMenu.shouldBe(visible).click();
        TestStep.pauseForViewing();
        TestStep.showCaption(browser, "US2 — aceder às definições da conta");
        myAccountOption.shouldBe(visible).click();
        TestStep.pauseForViewing();
        TestStep.showCaption(browser, "US2 — alterar o nickname");
        nicknameInput.shouldBe(visible).setValue(newNickname);
        TestStep.pauseForViewing();
        TestStep.showCaption(browser, "US2 — guardar o nickname");
        updateButton.shouldBe(visible).click();
        TestStep.pauseForViewing();
    }
}