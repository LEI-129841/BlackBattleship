import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * Classe Page Object para a UserStoryTest6.
 */
public class UserStory6 {

    private WebDriver driver;

    @FindBy(css = ".game-item:nth-child(1) .img-fluid")
    private WebElement battleshipGameImage;

    @FindBy(css = ".w-100:nth-child(2) > .btn .flex-grow-1")
    private WebElement playWithRobotButton;

    @FindBy(css = ".hover > .circle")
    private WebElement hoverCircleCell;

    /**
     * Construtor da classe UserStory6.
     *
     * @param driver Instância do WebDriver.
     */
    public UserStory6(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void selectBattleshipGame() {
        battleshipGameImage.click();
    }

    public void selectPlayWithRobot() {
        playWithRobotButton.click();
    }

    public void clickHoverCell() {
        hoverCircleCell.click();
    }
}