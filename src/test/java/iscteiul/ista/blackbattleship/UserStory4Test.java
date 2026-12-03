package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes de aceitação (caixa-preta) da User Story 4:
 * "Como jogador, quero criar um link de jogo para um amigo, para jogarmos juntos sem registo".
 * <p>
 * Usa o Page Object {@link UserStory4}; esta classe contém apenas código JUnit.
 */
public class UserStory4Test {

    private WebDriver driver;
    private UserStory4 page;

    /** Abre o Chrome com 1280x800 e navega para a página inicial. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1280, 800));
        page = new UserStory4(driver);
        page.openHomePage();
    }

    /** Fecha o browser no fim de cada teste. */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /** Verifica que é gerado um link de convite para jogar com um amigo. */
    @Test
    @DisplayName("US4 - Jogador cria um link de convite para jogar com um amigo")
    public void playerCanCreateInviteLink() {
        page.openBattleshipPage();
        page.createGameWithFriend();

        assertTrue(page.isInviteLinkDisplayed(), "O link de convite devia estar visível");
        assertFalse(page.getInviteLinkText().isEmpty(), "O link de convite não devia estar vazio");
        assertEquals("Share this link with a friend", page.getShareText());
    }
}