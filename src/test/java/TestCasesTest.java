import org.gucci.data.UserFactory;
import org.gucci.entities.User;
import org.gucci.layers.web.pages.home.HomePage;
import org.gucci.layers.web.pages.selections.TestCasesPage;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
@Tag(Tags.SMOKE)
@Tag(Tags.WEB)
public class TestCasesTest extends BaseWebTest{

    @Test
    public void TestCases(){
        User user = UserFactory.createDefaultUser();
        open("", HomePage.class)
                .waitForPageLoaded()
                .switchBetweenSection("Test Cases",TestCasesPage.class)
                .waitForPageLoaded();
    }
}
