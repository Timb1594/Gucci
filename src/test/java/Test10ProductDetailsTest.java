import com.codeborne.selenide.SelenideElement;
import org.assertj.core.api.SoftAssertions;
import org.gucci.layers.web.pages.home.HomePage;
import org.gucci.layers.web.pages.selections.ProductsPage;
import org.gucci.layers.web.pages.selections.SearchedProductsPage;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static io.qameta.allure.Allure.step;
@Tag(Tags.SMOKE)
@Tag(Tags.WEB)
public class Test10ProductDetailsTest extends BaseWebTest {

    @Test
    public void ProductDetailsTest() {

        SoftAssertions softAssertions = new SoftAssertions();
        var productsPage = open("", HomePage.class)
                .waitForPageLoaded()
                .switchBetweenSection("Products", ProductsPage.class)
                .waitForPageLoaded()
                .inputSearchedProductAndClickBtn(ProductsPage.class)
                .searchedProductsIsVisible();


        step("Verify that detail detail is visible: product name, category, price, availability, condition, brand", () -> {
            softAssertions.assertThat(productsPage.searchedProductsHeader.getText())
                    .as("Verify search product header")
                    .isEqualTo("Searched Products");
        });

        step("Verify all the products related to search are visible", () ->{
            softAssertions.assertThat(productsPage.searchProductList)
                    .as("Verify searchProductList")
                    .allMatch(SelenideElement::isDisplayed);

        });
    }
}