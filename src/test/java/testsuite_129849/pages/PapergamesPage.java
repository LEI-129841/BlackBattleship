package testsuite_129849.pages;

import com.codeborne.selenide.SelenideDriver;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;
import java.util.List;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * Classe base dos Page Objects da test suite 129849 (Selenide).
 * <p>
 * Reúne as interações comuns a todas as user stories: abrir a página inicial,
 * fechar a janela de consentimento de cookies, responder à janela "Who are you?"
 * (nickname de convidado) e abrir a página da Batalha Naval.
 */
public abstract class PapergamesPage {

    /** Nickname usado quando o site pede identificação a um convidado. */
    protected static final String NICKNAME = "Tester129849";

    /** Cartão do jogo Battleship na página inicial. */
    @FindBy(xpath = "//img[@alt='Battleship']")
    protected SelenideElement battleshipCard;

    /**
     * Abre a página inicial do papergames.io e fecha a janela de cookies, se aparecer.
     *
     * @param browser instância do Selenide usada no teste
     */
    public void openHomePage(SelenideDriver browser) {
        browser.open("/en/");
        dismissCookieConsent(browser);
    }

    /**
     * Clica no cartão Battleship e espera que a página da Batalha Naval carregue.
     *
     * @param browser instância do Selenide usada no teste
     */
    public void openBattleshipPage(SelenideDriver browser) {
        battleshipCard.shouldBe(visible).click();
        browser.webdriver().shouldHave(urlContaining("/battleship"));
    }

    /**
     * Fecha a janela de consentimento de cookies (Google Funding Choices), se aparecer.
     * Escolhe "Do not consent" quando essa opção existe; caso contrário, "Consent".
     *
     * @param browser instância do Selenide usada no teste
     */
    protected void dismissCookieConsent(SelenideDriver browser) {
        if (!appearsWithin(browser, By.cssSelector(".fc-consent-root"), 5)) {
            return; // a janela não apareceu: nada a fazer
        }
        List<WebElement> doNotConsent = browser.getWebDriver()
                .findElements(By.cssSelector(".fc-cta-do-not-consent"));
        if (!doNotConsent.isEmpty() && doNotConsent.get(0).isDisplayed()) {
            browser.$(".fc-cta-do-not-consent").click();
        } else {
            browser.$(".fc-cta-consent").click();
        }
        browser.$(".fc-consent-root").shouldNotBe(visible);
    }

    /**
     * Preenche o nickname e carrega em "Continue" se o site mostrar a janela "Who are you?"
     * (acontece quando o browser entra como convidado).
     *
     * @param browser instância do Selenide usada no teste
     */
    protected void enterNicknameIfAsked(SelenideDriver browser) {
        String nicknameInput = "//*[normalize-space()='Who are you?']/ancestor::*[.//input][1]//input";
        if (!appearsWithin(browser, By.xpath(nicknameInput), 5)) {
            return; // a janela não apareceu: nada a fazer
        }
        browser.$x(nicknameInput).setValue(NICKNAME);
        browser.$x("//button[normalize-space()='Continue']").shouldBe(visible).click();
    }

    /**
     * Espera, sem falhar, que um elemento fique visível.
     *
     * @return {@code true} se o elemento ficou visível dentro do tempo indicado
     */
    private boolean appearsWithin(SelenideDriver browser, By locator, int seconds) {
        try {
            browser.Wait().withTimeout(Duration.ofSeconds(seconds)).until(driver ->
                    driver.findElements(locator).stream().anyMatch(WebElement::isDisplayed));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
}
