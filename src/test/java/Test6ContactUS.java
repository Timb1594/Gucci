import org.gucci.layers.web.pages.home.HomePage;
import org.gucci.layers.web.pages.selections.ContactUsPage;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
@Tag(Tags.SMOKE)
@Tag(Tags.WEB)
public class Test6ContactUS extends BaseWebTest{

    @Test
    public void ContactUsTest(){

        open("", HomePage.class)
                .waitForPageLoaded()
                .switchBetweenSection("Contact us", ContactUsPage.class)
                .verifyGetInTouchIsVisible()
                .waitForPageLoaded()
                .fillUpContactDetails()
                .clickChooseFileAndUpload()
                .clickSubmitBtn()
                .verifySuccessMessageIsVisible()
                .clickHomeBtn(HomePage.class)
                .verifyHomePageIsVisible();




    }
}
