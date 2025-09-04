import org.gucci.data.UserFactory;
import org.gucci.entities.User;
import org.gucci.layers.web.pages.home.HomePage;
import org.gucci.layers.web.pages.selections.ProductsPage;
import org.gucci.layers.web.pages.signup_login.AccountCreatedPage;
import org.gucci.layers.web.pages.signup_login.LoginPage;
import org.gucci.layers.web.pages.signup_login.SignupPage;
import org.gucci.utils.WaitManager;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.time.Duration;
@Tag(Tags.SMOKE)
@Tag(Tags.WEB)
public class RegistrationTest extends BaseWebTest{

    @Test
    public void registrationUserTest(){

        User user = UserFactory.createDefaultUser();
        open("", HomePage.class)
                .waitForPageLoaded()
                .clickSignupLoginBtn()
                .waitForPageLoaded()
                .fillName(user.getName())
                .fillEmail(user.getEmail())
                .clickSignupBtn(SignupPage.class)
                .waitForPageLoaded()
                .signupNewUser(user)
                .waitForPageLoaded()
                .clickContinueBtn()
                .verifyLoggedInAsUserName(user)
                .clickDeleteAccountBtn()
                .waitForPageLoaded()
                .clickContinueBtn(HomePage.class);

        WaitManager.pauseInSeconds(5);




//        User user = new User();
//        user.setTitle("Mr");


//      var homePage =  open("", HomePage.class)
//                .waitForPageLoaded();
//      homePage.getBrands().forEach(System.out::println);
//
//
//        WaitManager.pauseInSeconds(5);

    }
}
