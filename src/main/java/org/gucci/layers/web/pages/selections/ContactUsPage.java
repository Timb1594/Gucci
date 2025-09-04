package org.gucci.layers.web.pages.selections;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import net.datafaker.Faker;
import org.gucci.layers.web.pages.BasePage;
import org.gucci.layers.web.pages.home.HomePage;

import java.io.File;

import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.page;


public class ContactUsPage extends BasePage<ContactUsPage> {
   public SelenideElement contactUsHeaderIsVisible = $x("//h2[@class='title text-center' and contains(text(), 'Contact ')]");
   public SelenideElement getInTouchHeaderIsVisible = $x("//h2[text()='Get In Touch']");
   public SelenideElement nameInput = $x("//input[@name='name']");
   public SelenideElement emailInput = $x("//input[@name='email']");
   public SelenideElement subjectInput = $x("//input[@name='subject']");
   public SelenideElement textAreaInput = $x("//textarea[@name='message']");
   public SelenideElement chooseFileBtn = $x("//input[@type='file']");
   public SelenideElement successMessage = $x("//div[text()='Success! Your details have been submitted successfully.']");
   public SelenideElement homeBtn = $x("//a[text()=' Home']");
   public SelenideElement submitBtn = $x("//input[@name='submit']");

Faker faker = new Faker();
    @Override
    public ContactUsPage waitForPageLoaded() {
        contactUsHeaderIsVisible.shouldBe(Condition.visible);
        return this;
    }

    public ContactUsPage verifySuccessMessageIsVisible(){
        successMessage.shouldHave(Condition.exactText("Success! Your details have been submitted successfully."));
        return this;
    }

    @Step("verify Get in Touch is visible")
    public ContactUsPage verifyGetInTouchIsVisible(){
        getInTouchHeaderIsVisible.shouldHave(Condition.exactText("Get In Touch"));
        return this;
    }

    public ContactUsPage fillUpContactDetails(){
        elementManager.input(nameInput, faker.name().firstName())
                .input(emailInput, faker.internet().emailAddress())
                .input(subjectInput, faker.internet().webdomain())
                .input(textAreaInput, faker.industrySegments().industry());
        return this;
    }

    public ContactUsPage clickChooseFileAndUpload() {
        File file = new File(
                getClass().getClassLoader().getResource("test_file").getFile()
        );
        chooseFileBtn.uploadFile(file); // <-- этого достаточно!
        return this;
    }

    public <T> T clickHomeBtn(Class<T> pageClass){
        elementManager.click(homeBtn);
        return Selenide.page (pageClass);
    }

    public ContactUsPage clickSubmitBtn(){
        elementManager.click(submitBtn);
        return this;
    }
}
