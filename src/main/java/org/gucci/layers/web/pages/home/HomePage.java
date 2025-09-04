package org.gucci.layers.web.pages.home;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.gucci.entities.User;
import org.gucci.layers.web.pages.signup_login.DeleteAccountPage;
import org.gucci.layers.web.pages.signup_login.LoginPage;
import org.gucci.layers.web.pages.signup_login.SignupPage;
import org.gucci.layers.web.pages.BasePage;
import org.openqa.selenium.By;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class HomePage extends BasePage <HomePage> {
    public SelenideElement header = $(By.id("header"));
    public SelenideElement featured_items = $(".features_items");


    public SelenideElement left_sidebar = $(".left-sidebar");
    public ElementsCollection brands = left_sidebar.$$x(".//div[@class='brands-name']//li[not(span[@class='pull-right'])]");

    public SelenideElement signUpLoginBtn = $x("//a[@href='/login']");
    public SelenideElement logoutBtn = $x("//i[@class='fa fa-lock']");
    public SelenideElement loggedInAsUserNameIsVisible = $x("//a[contains(text(), 'Logged in as')]");
    public SelenideElement deleteAccountButton = $x("//a[@href='/delete_account']");
    public SelenideElement contactUsBtn = $x("//a[normalize-space(text())='Contact us']");
    public SelenideElement testCasesBtn = $x("//a[text()=' Test Cases']");
    public SelenideElement subscribeEmailInput = $(By.id("subscribe_email"));
    public SelenideElement productsBtn = $x("//i[@class='material-icons card_travel']");
    public SelenideElement subscriptionHeader = $x("//div[@class='single-widget']/h2");
    public SelenideElement subscribeEmailBtn = $(By.id("subscribe"));
    public SelenideElement subscribedAlert = $x("//div[@class='alert-success alert']");
    public SelenideElement cart = $x("//a[@href='/view_cart']/i");


    SelenideElement homeOrange = $x("//a[@href='/' and contains(@style, 'orange')]");
    @Override
    public HomePage waitForPageLoaded() {
        homeOrange.shouldHave(Condition.attribute("style", "color: orange;"));
        return this;
    }
    @Step("click sign up login button ")
    public LoginPage clickSignupLoginBtn(){

        elementManager.click(signUpLoginBtn);
        return Selenide.page(LoginPage.class);
    }

//    public void switchBetweenSection(String section){
//        SelenideElement sectionElement = header.find(By.xpath(".//ul[@class='nav navbar-nav']//a[normalize-space(text())='" + section + "']"));
//        elementManager.click(sectionElement);
//    }

    public <T> T switchBetweenSection(String section, Class<T> pageClass) {
        SelenideElement sectionElement = header.find(By.xpath(
                ".//ul[@class='nav navbar-nav']//a[normalize-space(text())='" + section + "']"));

        elementManager.click(sectionElement);

        // Возвращает экземпляр нужной страницы (инициализированный POM)
        try {
            return pageClass.getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            throw new RuntimeException("Не удалось создать экземпляр " + pageClass.getSimpleName(), e);
        }


    }

    public HomePage verifyLoggedInAsUserName(User user){
        loggedInAsUserNameIsVisible.shouldBe(Condition.text("Logged in as "+user.getName()));
        return this;
    }
    public DeleteAccountPage clickDeleteAccountBtn(){
        elementManager.click(deleteAccountButton);
        return Selenide.page(DeleteAccountPage.class);
    }

    public <T> T clickLogoutBtn(Class<T> pageClass){
        elementManager.click(logoutBtn);
        return Selenide.page(pageClass);
    }

    public List<String> getBrands(){
        List<String> brandsList = new ArrayList<>();
        for(SelenideElement element: brands){
            brandsList.add(elementManager.getText(element));
        }
        return brandsList;
    }

    public HomePage verifyHomePageIsVisible(){
        homeOrange.shouldBe(Condition.visible);
        return this;
    }

//    public HomePage clickContactUsBtn(){
//        elementManager.click(contactUsBtn);
//        return Selenide.page()
//    }

}
