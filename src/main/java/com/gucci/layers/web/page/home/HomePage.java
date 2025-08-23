package com.gucci.layers.web.page.home;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import com.gucci.layers.web.page.BasePage;
import com.gucci.layers.web.page.SignupPage;

import static com.codeborne.selenide.Selenide.$x;

public class HomePage extends BasePage <HomePage> {
    SelenideElement homeOrange = $x("//a[@href='/' and contains(@style, 'orange')]");

    @Override
    public HomePage waitForPageLoaded() {
        homeOrange.shouldHave(Condition.attribute("style","color: orange;"));
        return this;
    }

    public SignupPage clickLogin_SignupBtn(){

        return new SignupPage();
    }
}
