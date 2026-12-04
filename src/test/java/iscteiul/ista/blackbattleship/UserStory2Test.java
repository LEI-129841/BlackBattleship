package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Testes de aceitação (caixa-preta) da UserStoryTest2: Alteração de nickname.
 */
public class UserStory2Test {

    private WebDriver driver;
    private UserStory2 userStoryPage;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1552, 832));
        userStoryPage = new UserStory2(driver);
        userStoryPage.openHomePage();
    }

    @Test
    @DisplayName("US2 - Utilizador atualiza o seu nickname com sucesso")
    public void testUpdateNickname() {
        userStoryPage.clickProfile();
        userStoryPage.clickMyAccount();
        userStoryPage.clickDisplayName();
        userStoryPage.enterNickname("Lei_129870");
        userStoryPage.clickUpdateButton();
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}