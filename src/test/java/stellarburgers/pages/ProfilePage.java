package stellarburgers.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProfilePage extends BasePage {

    private final By logoutButton = By.xpath("//button[text()='Выход']");
    private final By constructorButton = By.xpath("//p[text()='Конструктор']");
    private final By logoButton = By.xpath("//div[contains(@class,'AppHeader_header__logo')]");

    public ProfilePage(WebDriver driver) {
        super(driver);
    }

    @Step("Проверить, что открыт профиль")
    public boolean isProfileOpened() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(logoutButton)).isDisplayed();
    }

    @Step("Нажать Выход")
    public void clickLogoutButton() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutButton)).click();
    }

    @Step("Нажать Конструктор")
    public void clickConstructorButton() {
        wait.until(ExpectedConditions.elementToBeClickable(constructorButton)).click();
    }

    @Step("Нажать на логотип")
    public void clickLogoButton() {
        wait.until(ExpectedConditions.elementToBeClickable(logoButton)).click();
    }
}