package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.logging.Level;
import java.util.logging.Logger;

public class MainPageTest {
    private WebDriver driver;
    private MainPage mainPage;
    private WebDriverWait wait;

    @BeforeEach
    public void setUp() {
        Logger.getLogger("org.openqa.selenium").setLevel(Level.SEVERE);

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        // Inicializa a espera explícita
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://www.jetbrains.com/");

        mainPage = new MainPage(driver);
        mainPage.closePopUp();
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    // Teste 1: Utiliza Thread.sleep() para pausas fixas
    @Test
    public void search() throws InterruptedException {
        Thread.sleep(2000); // Pausa fixa inicial
        mainPage.searchButton.click();
        Thread.sleep(2000); // Pausa fixa após clicar

        WebElement searchField = driver.findElement(By.cssSelector("[data-test-id='search-input']"));
        searchField.sendKeys("Selenium");
        Thread.sleep(2000); // Pausa fixa após escrever

        WebElement submitButton = driver.findElement(By.cssSelector("button[data-test='full-search-button']"));
        submitButton.click();
        Thread.sleep(2000); // Pausa fixa após submeter

        WebElement searchPageField = driver.findElement(By.cssSelector("input[data-test-id='search-input']"));
        assertEquals("Selenium", searchPageField.getAttribute("value"));
    }

    // Teste 2: Utiliza WebDriverWait e ExpectedConditions (esperas explícitas)
    @Test
    public void toolsMenu() {
        WebElement menuBtn = wait.until(ExpectedConditions.elementToBeClickable(mainPage.toolsMenu));
        menuBtn.click();

        WebElement menuPopup = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div[data-test='main-submenu']")));
        assertTrue(menuPopup.isDisplayed());
    }

    // Teste 3: Mistura ambas as abordagens para demonstrar o uso de ferramentas diferentes
    @Test
    public void navigationToAllTools() throws InterruptedException {
        Thread.sleep(1500); // Exemplo de Thread.sleep misturado

        WebElement devToolsBtn = wait.until(ExpectedConditions.elementToBeClickable(mainPage.seeDeveloperToolsButton));
        devToolsBtn.click();

        Thread.sleep(1500); // Outro Thread.sleep

        WebElement findToolsBtn = wait.until(ExpectedConditions.elementToBeClickable(mainPage.findYourToolsButton));
        findToolsBtn.click();

        assertTrue(driver.getCurrentUrl().contains("/products/"));
        assertEquals("All Developer Tools and Products by JetBrains", driver.getTitle());
    }
}