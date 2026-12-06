package testsuite_129849.tests;

import com.codeborne.selenide.SelenideConfig;
import com.codeborne.selenide.SelenideDriver;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Classe base dos testes da test suite 129849.
 * <p>
 * Abre um Chrome "limpo" (convidado, sem conta) configurado para o papergames.io
 * e regista os passos do Selenide no relatório Allure.
 */
abstract class PapergamesSelenide {

    private static final String LISTENER = "allure-papergames-129849";

    /** Browser controlado pelo Selenide. */
    protected SelenideDriver browser;

    /** Configura o Chrome e o listener do Allure antes de cada teste. */
    @BeforeEach
    void configureChrome() {
        ChromeOptions chrome = new ChromeOptions().addArguments("--window-size=1440,1000");
        browser = new SelenideDriver(new SelenideConfig()
                .browser("chrome")
                .baseUrl("https://papergames.io")
                .browserCapabilities(chrome)
                .timeout(20_000)
                .screenshots(true)
                .savePageSource(false));
        SelenideLogger.addListener(LISTENER, new AllureSelenide()
                .includeSelenideSteps(true).screenshots(true).savePageSource(false));
    }

    /** Fecha o browser e remove o listener do Allure depois de cada teste. */
    @AfterEach
    void closeChrome() {
        try {
            browser.close();
        } finally {
            SelenideLogger.removeListener(LISTENER);
        }
    }
}
