import org.gucci.data.UserFactory;
import org.gucci.entities.User;
import org.gucci.layers.web.pages.home.HomePage;
import org.gucci.layers.web.pages.signup_login.LoginPage;
import org.gucci.layers.web.pages.signup_login.SignupPage;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.shadow.com.univocity.parsers.annotations.Headers;
@Tag(Tags.SMOKE)
@Tag(Tags.WEB)
public class LogoutTest extends BaseWebTest{

    @Test
    public void LogoutUserTest(){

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
                .clickLogoutBtn(LoginPage.class)
                .verifyLoginToYourAccountIsVisible();
    }
}
