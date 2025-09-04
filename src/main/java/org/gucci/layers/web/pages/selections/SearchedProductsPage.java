package org.gucci.layers.web.pages.selections;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import org.gucci.layers.web.pages.BasePage;

import static com.codeborne.selenide.Selenide.$x;

public class SearchedProductsPage extends BasePage<SearchedProductsPage> {

    public SelenideElement searchedProductsHeader = $x("//h2[text()='Searched Products']");
    public SelenideElement searchedProduct = $x("//a[i[@class='fa fa-shopping-cart'] and contains(text(), 'Cart')]");




    @Override
    public SearchedProductsPage waitForPageLoaded() {
        searchedProductsHeader.shouldHave(Condition.exactText("Searched Products"));
        return this;
    }

    public SearchedProductsPage searchedProductsIsVisible(){
        searchedProduct.shouldBe(Condition.visible);
        return this;
    }
}
