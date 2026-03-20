package stellarburgers.tests;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import stellarburgers.api.UserApiClient;
import stellarburgers.base.BaseTest;
import stellarburgers.pojo.User;
import stellarburgers.pages.LoginPage;
import stellarburgers.pages.MainPage;
import stellarburgers.pages.RegisterPage;
import stellarburgers.utils.TestData;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class RegisterTest extends BaseTest {

    private final UserApiClient api = new UserApiClient();

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "yandex"})
    void registerUserSuccessfully(String browser) {
        openBrowser(browser);

        RegisterPage register = new RegisterPage(driver);
        LoginPage login = new LoginPage(driver);
        MainPage main = new MainPage(driver);

        user = TestData.createUser();

        register.open();
        register.register(user.getName(), user.getEmail(), user.getPassword());

        login.login(user.getEmail(), user.getPassword());
        accessToken = api.loginUser(user).then().extract().path("accessToken");

        main.open();
        assertTrue(main.isLoggedIn());
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "yandex"})
    void registerWithShortPassword(String browser) {
        openBrowser(browser);

        RegisterPage register = new RegisterPage(driver);
        User badUser = TestData.createUserWithShortPassword();

        register.open();
        register.register(badUser.getName(), badUser.getEmail(), badUser.getPassword());

        assertTrue(register.isPasswordErrorShown());
    }
}