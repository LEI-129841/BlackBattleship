import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * Classe Page Object para a UserStoryTest2.
 * Gere a alteração do nickname do utilizador.
 */
public class UserStory2 {

    private WebDriver driver;

    @FindBy(css = ".credit")
    private WebElement profileButton;

    @FindBy(css = ".cdk-focused > .mat-mdc-menu-item-text > span")
    private WebElement myAccountOption;

    @FindBy(css = "app-navigation > .d-flex")
    private WebElement displayNameField;

    @FindBy(id = "mat-input-serverApp0")
    private WebElement nicknameInput;

    @FindBy(css = ".btn-secondary")
    private WebElement updateButton;

    /**
     * Construtor da classe UserStory2.
     *
     * @param driver Instância do WebDriver.
     */
    public UserStory2(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void clickProfile() {
        profileButton.click();
    }

    public void clickMyAccount() {
        myAccountOption.click();
    }

    public void clickDisplayName() {
        displayNameField.click();
    }

    public void enterNickname(String nickname) {
        nicknameInput.clear();
        nicknameInput.sendKeys(nickname);
    }

    public void clickUpdateButton() {
        updateButton.click();
    }
}