package org.gucci.layers.web.pages.signup_login;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.gucci.entities.User;
import org.gucci.layers.web.pages.BasePage;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class SignupPage extends BasePage<SignupPage> {

    public SelenideElement enterAccountInformationHeader = $x("//b[text()='Enter Account Information']");
    public SelenideElement password = $(By.id("password"));
    public SelenideElement selectDays = $(By.id("days"));
    public SelenideElement selectMonths = $(By.id("months"));
    public SelenideElement selectYears = $(By.id("years"));
    public SelenideElement checkboxNewsLetter = $(By.id("newsletter"));
    public SelenideElement checkboxOption = $(By.id("optin"));
    public SelenideElement firstNameInput = $(By.id("first_name"));
    public SelenideElement lastNameInput = $(By.id("last_name"));
    public SelenideElement companyInput = $(By.id("company"));
    public SelenideElement address1Input = $(By.id("address1"));
    public SelenideElement address2Input = $(By.id("address2"));
    public SelenideElement countrySelect = $(By.id("country"));
    public SelenideElement state = $(By.id("state"));
    public SelenideElement city = $(By.id("city"));
    public SelenideElement zipcode = $(By.id("zipcode"));
    public SelenideElement mobile_number = $(By.id("mobile_number"));
    public SelenideElement createAccountButton = $x("//button[@data-qa='create-account']");
    public SelenideElement name = $(By.id("name"));
    public SelenideElement email = $(By.id("email"));

    @Override
    public SignupPage waitForPageLoaded() {
        enterAccountInformationHeader.shouldHave(Condition.exactText("Enter Account Information"));
        return this;
    }

    public AccountCreatedPage signupNewUser(User user){
        elementManager.click($x("//input[@value='"+ user.getTitle() +"']"))
                .verifyAttributeValue(name, "value", user.getName())
                .verifyAttributeValue(email,"value", user.getEmail())
                .input(password, user.getPassword());
        selectDateMonthYearCalendar(user.getDateOfBirth());

        elementManager.input(firstNameInput, user.getFirstName())
                .input(lastNameInput, user.getLastName())
                .input(companyInput, user.getCompany())
                .input(address1Input, user.getAddress1())
                .input(address2Input, user.getAddress2())
                .selectByValue(countrySelect, user.getCountry().getCountry())
                .input(state, user.getState())
                .input(city, user.getCity())
                .input(zipcode, user.getZipcode())
                .input(mobile_number, user.getMobile_number())
                .click(createAccountButton);

        return Selenide.page(AccountCreatedPage.class);
    }

    public SignupPage selectDateMonthYearCalendar(String dateMonthYear){

        String[] dateMonthYearParts = dateMonthYear.split("/");
        String day = dateMonthYearParts[0];
        String month = dateMonthYearParts[1];
        String year = dateMonthYearParts[2];

        elementManager.selectByValue(selectDays, day);
        elementManager.selectByValue(selectMonths, month);
        elementManager.selectByValue(selectYears, year);
        return this;
    }

//    public <T> T fillSignupDetails(String name, String email, Class<T> pageClass){
//        elementManager
//                .input(name)
//                .input(email)
//                .click(bu)
//
//    }

}
