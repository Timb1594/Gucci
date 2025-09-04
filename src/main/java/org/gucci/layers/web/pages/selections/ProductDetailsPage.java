package org.gucci.layers.web.pages.selections;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import org.gucci.layers.web.pages.BasePage;

import static com.codeborne.selenide.Selenide.$x;

public class ProductDetailsPage extends BasePage<ProductDetailsPage> {
    public SelenideElement writeYourReviewHeader = $x("//a[text()='Write Your Review']");
    public SelenideElement productDetails = $x("//div[@class='product-information']");


    @Override
    public ProductDetailsPage waitForPageLoaded() {
        productDetails.shouldBe(Condition.visible);
        return this;
    }

    public ProductDetailsPage verifyDetailPageIsVisible(){
        writeYourReviewHeader.shouldHave(Condition.exactText("Write Your Review"));
        return this;
    }
}
