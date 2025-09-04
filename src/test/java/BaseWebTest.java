import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.gucci.layers.web.manager.WebDriverManager;
import org.gucci.layers.web.pages.home.HomePage;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

import static com.codeborne.selenide.Selenide.executeJavaScript;
import static org.gucci.config.ConfigurationManager.getAppConfig;

public class BaseWebTest {

    private final String BASE_URL = getAppConfig().baseUrl();

    public <T> T open(String endPoint, Class<T> clazz){

        Selenide.open(BASE_URL, HomePage.class)
                .waitForPageLoaded();
        return Selenide.open(String.format("%s/%s", BASE_URL, endPoint), clazz);
    }


    @BeforeAll
    public static void setup(){
        WebDriverManager.configureBasicWebDriver();
        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide()
                        .screenshots(true)
                        .savePageSource(true));
    }

//    @BeforeEach
//    public void removeAds() {
//        // Удаляем Google Ads (часто в iframe)
//        executeJavaScript("document.querySelectorAll('iframe[id^=\"aswift\"]').forEach(e => e.remove());");
//        executeJavaScript("document.querySelectorAll('iframe[id^=\"google_ads\"]').forEach(e => e.remove());");
//    }

    @AfterAll
    public static void tearDown(){
        SelenideLogger.removeListener("AllureSelenide");
    }
}
