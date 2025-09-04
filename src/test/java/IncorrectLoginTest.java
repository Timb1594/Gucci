import org.gucci.data.UserFactory;
import org.gucci.entities.User;
import org.gucci.layers.web.pages.home.HomePage;
import org.gucci.layers.web.pages.signup_login.LoginPage;
import org.gucci.layers.web.pages.signup_login.SignupPage;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
@Tag(Tags.SMOKE)
@Tag(Tags.WEB)
public class IncorrectLoginTest extends BaseWebTest{


    @Test
    public void IncorrectLoginTest1(){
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
                .fillLoginInput("timb1592@gmail.com", "1234r5", LoginPage.class)
                .verifyLoginIncorrectValidationMessage();


    }
}
