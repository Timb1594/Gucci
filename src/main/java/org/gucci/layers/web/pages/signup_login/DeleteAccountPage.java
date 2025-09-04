package org.gucci.layers.web.pages.signup_login;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.gucci.layers.web.pages.BasePage;
import org.gucci.layers.web.pages.home.HomePage;
import org.gucci.layers.web.pages.selections.TestCasesPage;

import static com.codeborne.selenide.Selenide.$x;

public class DeleteAccountPage extends BasePage<DeleteAccountPage> {

    public SelenideElement testCasesOrange = $x("//a[@href='/test_cases' and contains(@style, 'color: orange;')]");
    public SelenideElement testCasesHeader = $x("//h2[@class='title text-center']/child::b");
    public SelenideElement continueBtn = $x("//a[@data-qa='continue-button']");
    public SelenideElement deletedAccountTextIsVisible = $x("//b[text()='Account Deleted!']");

    public <T> T clickContinueBtn(Class <T> pageClass){
        elementManager.click(continueBtn);
        return Selenide.page(pageClass);
    }


    @Override
    public DeleteAccountPage waitForPageLoaded() {
        deletedAccountTextIsVisible.shouldBe(Condition.visible);
        return this;
    }
}
