import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

/**
 * Classe de Teste JUnit para a UserStoryTest2.
 */
public class UserStory2Test {

    private WebDriver driver;
    private UserStory2 userStoryPage;

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().setSize(new Dimension(1552, 832));
        driver.get("https://papergames.io/pt-br/");
        userStoryPage = new UserStory2(driver);
    }

    @Test
    public void testUpdateNickname() {
        userStoryPage.clickProfile();
        userStoryPage.clickMyAccount();
        userStoryPage.clickDisplayName();
        userStoryPage.enterNickname("Lei_129870");
        userStoryPage.clickUpdateButton();
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}