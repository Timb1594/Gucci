package org.gucci.layers.web.pages.signup_login;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.gucci.layers.web.pages.BasePage;
import org.gucci.layers.web.pages.home.HomePage;
import org.openqa.selenium.WebElement;

import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.element;

public class AccountCreatedPage extends BasePage<AccountCreatedPage> {

    public SelenideElement accountCreatedIsVisible = $x("//b[text()='Account Created!']");
    public SelenideElement continueButton = $x("//a[@data-qa='continue-button']");




    @Step("click continue btn")
    public HomePage clickContinueBtn() {
        elementManager.click(continueButton);
        return new HomePage();
    }

    @Override
    public AccountCreatedPage waitForPageLoaded() {
        accountCreatedIsVisible.shouldHave(Condition.exactText("Account Created!"));
        return this;
    }
}
