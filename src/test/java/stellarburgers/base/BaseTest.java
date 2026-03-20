package stellarburgers.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import stellarburgers.api.UserApiClient;
import stellarburgers.pojo.User;
import stellarburgers.utils.TestData;

public class BaseTest {

    protected WebDriver driver;
    protected User user;
    protected String accessToken;

    protected UserApiClient apiClient = new UserApiClient();

    @Step("Открыть браузер")
    protected void openBrowser(String browser) {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1920,1080");

        if ("yandex".equalsIgnoreCase(browser)) {
            WebDriverManager.chromedriver().browserVersion("142").setup();
            options.setBinary("C:\\Users\\vikaa\\AppData\\Local\\Yandex\\YandexBrowser\\Application\\browser.exe");
        } else {
            WebDriverManager.chromedriver().setup();
        }

        driver = new ChromeDriver(options);
    }

    @Step("Создать пользователя через API")
    protected void createUser() {
        user = TestData.createUser();
        Response response = apiClient.createUser(user);
        accessToken = response.then().extract().path("accessToken");
    }

    @AfterEach
    void tearDown() {
        if (accessToken != null) {
            apiClient.deleteUser(accessToken);
        }
        if (driver != null) {
            driver.quit();
        }
    }
}