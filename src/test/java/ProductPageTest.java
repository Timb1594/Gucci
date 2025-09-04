import org.assertj.core.api.SoftAssertions;
import org.gucci.data.UserFactory;
import org.gucci.entities.User;
import org.gucci.layers.web.pages.home.HomePage;
import org.gucci.layers.web.pages.selections.ProductDetailsPage;
import org.gucci.layers.web.pages.selections.ProductsPage;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static io.qameta.allure.Allure.step;
@Tag(Tags.SMOKE)
@Tag(Tags.WEB)
public class ProductPageTest extends BaseWebTest{

    @Test
    public void ProductsTest(){
        SoftAssertions softAssertions = new SoftAssertions();

        User user = UserFactory.createDefaultUser();
        var productPage = open("", HomePage.class)
                .waitForPageLoaded()
                .switchBetweenSection("Products", ProductsPage.class)
                .waitForPageLoaded()
                .clickProductDetailPageBtn(ProductDetailsPage.class)
                .waitForPageLoaded()
                .verifyDetailPageIsVisible();


//        step("Verify that detail is visible: product name, category, price, availability, condition, brand", () ->{
//            softAssertions.assertThat(productPage.)
//        })
    }
}
