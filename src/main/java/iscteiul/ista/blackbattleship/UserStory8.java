import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * Classe Page Object para a UserStoryTest8.
 * Contém os localizadores e operações para selecionar Batalha Naval contra robô e disparar míssil especial.
 */
public class UserStory8 {

    private WebDriver driver;

    @FindBy(css = ".game-item:nth-child(1) .img-fluid")
    private WebElement battleshipGameImage;

    @FindBy(css = ".w-100:nth-child(2) > .btn .flex-grow-1")
    private WebElement playWithRobotButton;

    @FindBy(css = ".weapon-button:nth-child(2) > img")
    private WebElement specialWeaponButton;

    @FindBy(css = ".cell-4-4 .circle")
    private WebElement targetCell;

    /**
     * Construtor da classe UserStory8.
     *
     * @param driver Instância do WebDriver.
     */
    public UserStory8(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void selectBattleshipGame() {
        battleshipGameImage.click();
    }

    public void selectPlayWithRobot() {
        playWithRobotButton.click();
    }

    public void selectSpecialWeapon() {
        specialWeaponButton.click();
    }

    public void clickTargetCell() {
        targetCell.click();
    }
}