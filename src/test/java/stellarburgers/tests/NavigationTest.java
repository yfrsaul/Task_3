package stellarburgers.tests;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import stellarburgers.base.BaseTest;
import stellarburgers.pages.LoginPage;
import stellarburgers.pages.MainPage;
import stellarburgers.pages.ProfilePage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class NavigationTest extends BaseTest {

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "yandex"})
    void openPersonalAccount(String browser) {
        openBrowser(browser);
        createUser();

        MainPage main = new MainPage(driver);
        LoginPage login = new LoginPage(driver);
        ProfilePage profile = new ProfilePage(driver);

        main.open();
        main.clickLoginButton();
        login.login(user.getEmail(), user.getPassword());
        main.clickPersonalAccount();

        assertTrue(profile.isProfileOpened());
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "yandex"})
    void goToConstructorByConstructorButton(String browser) {
        openBrowser(browser);
        createUser();

        MainPage main = new MainPage(driver);
        LoginPage login = new LoginPage(driver);
        ProfilePage profile = new ProfilePage(driver);

        main.open();
        main.clickLoginButton();
        login.login(user.getEmail(), user.getPassword());
        main.clickPersonalAccount();
        profile.clickConstructorButton();

        assertTrue(main.isBunsActive());
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "yandex"})
    void goToConstructorByLogo(String browser) {
        openBrowser(browser);
        createUser();

        MainPage main = new MainPage(driver);
        LoginPage login = new LoginPage(driver);
        ProfilePage profile = new ProfilePage(driver);

        main.open();
        main.clickLoginButton();
        login.login(user.getEmail(), user.getPassword());
        main.clickPersonalAccount();
        profile.clickLogoButton();

        assertTrue(main.isBunsActive());
    }
}