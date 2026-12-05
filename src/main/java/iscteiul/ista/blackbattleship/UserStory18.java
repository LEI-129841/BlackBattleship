package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * Page Object da User Story 18.
 */
public class UserStory18 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By shopMenu = By.cssSelector(".cdk-focused > .hide-if-collapsed");
    private final By coinsLink = By.linkText("Coins");
    private final By breadcrumbShop = By.cssSelector(".xng-breadcrumb-link");
    private final By avatarsCategory = By.cssSelector(".box-shadow-1:nth-child(2) .w-75");
    private final By buyAvatarButton = By.cssSelector(".h-100:nth-child(1) > .h-100 > app-shop-purchase-product-button > .btn");
    private final By confirmButton = By.cssSelector(".btn-secondary:nth-child(2)");
    private final By emojisCategory = By.cssSelector(".box-shadow-1:nth-child(3) .w-75");

    public UserStory18(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openHomePage() {
        driver.get("https://papergames.io/en/battleship");
    }

    public void openShop() {
        wait.until(ExpectedConditions.elementToBeClickable(shopMenu)).click();
    }

    public void selectCoins() {
        wait.until(ExpectedConditions.elementToBeClickable(coinsLink)).click();
    }

    public void returnToShop() {
        wait.until(ExpectedConditions.elementToBeClickable(breadcrumbShop)).click();
    }

    public void selectAvatars() {
        wait.until(ExpectedConditions.elementToBeClickable(avatarsCategory)).click();
    }

    public void buyAvatar() {
        wait.until(ExpectedConditions.elementToBeClickable(buyAvatarButton)).click();
    }

    public void confirmPurchase() {
        wait.until(ExpectedConditions.elementToBeClickable(confirmButton)).click();
    }

    public void selectEmojis() {
        wait.until(ExpectedConditions.elementToBeClickable(emojisCategory)).click();
    }

    public boolean isEmojisCategoryDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(emojisCategory)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}