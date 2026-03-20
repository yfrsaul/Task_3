package stellarburgers.tests;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import stellarburgers.base.BaseTest;
import stellarburgers.pages.MainPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ConstructorTest extends BaseTest {

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "yandex"})
    void openBunsTab(String browser) {
        openBrowser(browser);

        MainPage main = new MainPage(driver);
        main.open();
        main.clickSaucesTab();
        main.clickBunsTab();

        assertTrue(main.isBunsActive());
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "yandex"})
    void openSaucesTab(String browser) {
        openBrowser(browser);

        MainPage main = new MainPage(driver);
        main.open();
        main.clickSaucesTab();

        assertTrue(main.isSaucesActive());
    }

    @ParameterizedTest
    @ValueSource(strings = {"chrome", "yandex"})
    void openFillingsTab(String browser) {
        openBrowser(browser);

        MainPage main = new MainPage(driver);
        main.open();
        main.clickFillingsTab();

        assertTrue(main.isFillingsActive());
    }
}