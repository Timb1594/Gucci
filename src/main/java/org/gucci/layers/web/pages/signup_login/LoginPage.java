package org.gucci.layers.web.pages.signup_login;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.gucci.layers.web.pages.BasePage;

import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.page;

public class LoginPage extends BasePage<LoginPage> {

    public SelenideElement signUpHeaderIsVisible= $x("//h2[text()='New User Signup']");
    public SelenideElement loginToYourAccountHeader= $x("//h2[text()='Login to your account']");
    public SelenideElement signUpName = $x("//input[@name='name']");
    public SelenideElement signUpEmail = $x("//input[@data-qa='signup-email']");
    public SelenideElement signUpButton = $x("//button[@data-qa='signup-button']");
    public SelenideElement loginEmailInput = $x("//input[@data-qa='login-email']");
    public SelenideElement loginPasswordInput = $x("//input[@data-qa='login-password']");
    public SelenideElement loginButton = $x("//button[@data-qa='login-button']");
    public SelenideElement incorrectEmailOrPasswordError = $x("//input[@placeholder='Password']/following-sibling::p[text()='Your email or password is incorrect!']");
    public SelenideElement homePageBtn = $x("//a[normalize-space(text())='Home']");
    public SelenideElement emailAlreadyExistError = $x("//p[normalize-space(text())='Email Address already exist!']");
    public SelenideElement warningEmailAlreadyExist = $x("//p[normalize-space(text())='Email Address already exist!']");
    public SelenideElement warningIncorrectParams = $x("//p[text()='Your email or password is incorrect!']");
    public SelenideElement homePage = $x("//a[normalize-space(text())='Home']");

    @Override
    public LoginPage waitForPageLoaded() {
        loginToYourAccountHeader.shouldHave(Condition.exactText("Login to your account"));
        return this;
    }
    @Step("input user name {0}")
    public LoginPage fillName(String name){
        elementManager.input(signUpName, name);
        return this;
    }

    @Step("input user email {0}")
    public LoginPage fillEmail(String email){
        elementManager.input(signUpEmail, email);
        return this;
    }

    @Step("click signup Btn {0}")
    public <T> T clickSignupBtn(Class<T> pageClass){
        elementManager.click(signUpButton);
        return page(pageClass);
    }

    @Step("fill email and password {1}")
    public <T> T fillLoginInput(String email, String password, Class<T> pageClass){
        elementManager
                .input(loginEmailInput, email)
                .input(loginPasswordInput, password)
                .click(loginButton);
        return page(pageClass);
    }

    public <T> T fillSignupDetails(String name, String email, Class<T> pageClass){
        elementManager
                .input(signUpName, name)
                .input(signUpEmail, email)
                .click(signUpButton);
        return page(pageClass);
    }


    public LoginPage verifyLoginToYourAccountIsVisible(){
        loginToYourAccountHeader.shouldBe(Condition.exactText("Login to your account"));
        return this;
    }

    @Step("Verify error 'Email Address already exist!'")
    public LoginPage verifyLoginIncorrectValidationMessage(){
        warningIncorrectParams.shouldHave(Condition.exactText("Your email or password is incorrect!"));
        return this;
    }

    @Step("Verify error 'Email Address already exist")
    public LoginPage verifyExistingEmail(){
        warningEmailAlreadyExist.shouldHave(Condition.exactText("Email Address already exist!"));
        return this;
    }

    public <T> T clickLoginBtn(Class<T> pageClass){
        loginButton.click();
        return Selenide.page(pageClass);
    }
}
