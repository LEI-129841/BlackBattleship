package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * Encapsula a navegacao e interacao com a pagina da loja.
 */
public class ShopPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Seletor para o container principal ou titulo da loja
    @FindBy(css = ".shop-container, .store-page, [data-test='shop-section']")
    private WebElement shopContainer;

    // Seletor para uma categoria de itens na loja (ex: avatares, emojis)
    @FindBy(css = ".shop-category, .avatar-tab, [data-test='shop-category-item']")
    private WebElement shopCategoryItem;

    public ShopPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    /**
     * Verifica se a pagina da loja esta visivel.
     * @return true se o container da loja estiver visivel.
     */
    public boolean isShopVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(shopContainer)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Clica numa categoria de itens da loja.
     */
    public void clickShopCategory() {
        wait.until(ExpectedConditions.elementToBeClickable(shopCategoryItem));
        shopCategoryItem.click();
    }
}
