package org.gucci.layers.web.pages.selections;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.gucci.layers.web.pages.BasePage;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class ProductsPage extends BasePage<ProductsPage> {
    public SelenideElement allProducts = $x("//h2[text()='All Products']");
    public SelenideElement firstProductBtn = $x("//a[@href='/product_details/1']");
    public SelenideElement inputSearchedProductName = $x("//input[@name='search']");
    public SelenideElement searchedProductBtn = $x("//button[@id='submit_search']");
    public SelenideElement searchedProductsHeader = $x("//h2[text()='Searched Products']");
    public SelenideElement searchedProduct = $x("//a[i[@class='fa fa-shopping-cart'] and contains(text(), 'Cart')]");
    public SelenideElement featuresItemsForm = $(".features_items");
    public ElementsCollection searchProductList = featuresItemsForm.$$("col-sm-4");


    public ProductsPage searchedProductsIsVisible(){
        searchedProduct.shouldBe(Condition.visible);
        return this;
    }

    String product1 = "Blue top";
    @Override
    public ProductsPage waitForPageLoaded() {
        allProducts.shouldHave(Condition.exactText("All Products"));
        return this;
    }

    public <T> T clickProductDetailPageBtn(Class<T> pageClass){
        elementManager.click(firstProductBtn.scrollTo());
        return Selenide.page(pageClass);
    }

    public <T> T inputSearchedProductAndClickBtn(Class<T> pageClass){
        elementManager.input(inputSearchedProductName, product1)
                .click(searchedProductBtn);
        return Selenide.page(pageClass);
    }
}
