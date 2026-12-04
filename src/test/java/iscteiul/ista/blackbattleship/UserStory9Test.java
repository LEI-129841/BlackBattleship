import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

/**
 * Classe de Teste JUnit para a UserStoryTest9.
 */
public class UserStory9Test {

    private WebDriver driver;
    private UserStory9 userStoryPage;

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://papergames.io/pt-br/");
        userStoryPage = new UserStory9(driver);
    }

    @Test
    public void testUserStory9() {
        userStoryPage.selectBattleshipGame();
        userStoryPage.selectPlayWithRobot();
        userStoryPage.clickTarget();
        userStoryPage.clickHoverCell();
        userStoryPage.clickQuestionIcon();
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
