package iscteiul.ista.blackbattleship.testsuite_129829.pages;

import com.codeborne.selenide.SelenideDriver;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;

public class ShopPage {

    @FindBy(css = "app-shop-home .product-selector")
    private SelenideElement shopCategories;

    @FindBy(css = "app-shop-home a[href='/en/shop/virtual-coins']")
    private SelenideElement coinsCategory;

    @FindBy(css = "app-shop-home a[href='/en/shop/avatars']")
    private SelenideElement avatarsCategory;

    @FindBy(css = "app-shop-home a[href='/en/shop/emojis']")
    private SelenideElement emojisCategory;

    public void openShop(SelenideDriver browser) {
        browser.open("/en/shop");
    }

    public boolean isShopLoaded() {
        return shopCategories.shouldBe(visible).isDisplayed();
    }

    public boolean areAllCategoriesDisplayed() {
        return isShopLoaded()
                && coinsCategory.shouldBe(visible).isDisplayed()
                && avatarsCategory.shouldBe(visible).isDisplayed()
                && emojisCategory.shouldBe(visible).isDisplayed();
    }
}