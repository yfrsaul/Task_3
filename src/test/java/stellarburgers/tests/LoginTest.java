package stellarburgers.tests;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import stellarburgers.base.BaseTest;
import stellarburgers.pages.ForgotPasswordPage;
import stellarburgers.pages.LoginPage;
import stellarburgers.pages.MainPage;
import stellarburgers.pages.RegisterPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest extends BaseTest {

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "yandex"})
    void loginFromMainPage(String browser) {
        openBrowser(browser);
        createUser();

        MainPage main = new MainPage(driver);
        LoginPage login = new LoginPage(driver);

        main.open();
        main.clickLoginButton();
        login.login(user.getEmail(), user.getPassword());

        assertTrue(main.isLoggedIn());
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "yandex"})
    void loginFromPersonalAccount(String browser) {
        openBrowser(browser);
        createUser();

        MainPage main = new MainPage(driver);
        LoginPage login = new LoginPage(driver);

        main.open();
        main.clickPersonalAccount();
        login.login(user.getEmail(), user.getPassword());

        assertTrue(main.isLoggedIn());
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "yandex"})
    void loginFromRegisterPage(String browser) {
        openBrowser(browser);
        createUser();

        RegisterPage register = new RegisterPage(driver);
        LoginPage login = new LoginPage(driver);
        MainPage main = new MainPage(driver);

        register.open();
        register.clickLoginLink();
        login.login(user.getEmail(), user.getPassword());

        assertTrue(main.isLoggedIn());
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "yandex"})
    void loginFromForgotPassword(String browser) {
        openBrowser(browser);
        createUser();

        ForgotPasswordPage forgot = new ForgotPasswordPage(driver);
        LoginPage login = new LoginPage(driver);
        MainPage main = new MainPage(driver);

        forgot.open();
        forgot.clickLoginLink();
        login.login(user.getEmail(), user.getPassword());

        assertTrue(main.isLoggedIn());
    }
}