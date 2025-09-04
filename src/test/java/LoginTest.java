import io.qameta.allure.Owner;
import org.gucci.data.UserFactory;
import org.gucci.entities.User;
import org.gucci.layers.web.pages.home.HomePage;
import org.gucci.layers.web.pages.signup_login.LoginPage;
import org.gucci.layers.web.pages.signup_login.SignupPage;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
@Tag(Tags.SMOKE)
@Tag(Tags.WEB)
public class LoginTest extends BaseWebTest {

    @Test
    @DisplayName("Авторизация с валидными данными")
    @Owner("Tim")
    @Tag("Test Case 2")
    @Disabled("Disabled by Tim")
    public void LoginUserTest() {

        User user = UserFactory.createDefaultUser();
        open("", HomePage.class)
                .waitForPageLoaded()
                .clickSignupLoginBtn()
                .waitForPageLoaded()
                .verifyLoginToYourAccountIsVisible()
                .fillName(user.getName())
                .fillEmail(user.getEmail())
                .clickSignupBtn(SignupPage.class)
                .waitForPageLoaded()
                .signupNewUser(user)
                .waitForPageLoaded()
                .clickContinueBtn()
                .waitForPageLoaded()
                .clickLogoutBtn(LoginPage.class)
                .waitForPageLoaded()
                .fillLoginInput(user.getEmail(), user.getPassword(), HomePage.class)
                .verifyLoggedInAsUserName(user)
                .clickDeleteAccountBtn()
                .waitForPageLoaded();
    }
}