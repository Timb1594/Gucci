package org.gucci.data.mockDataService;

import net.datafaker.Faker;
import lombok.Getter;

@Getter
public class MockDataService {
    private final Faker faker = new Faker();

    private String savedPassword;
    private String savedEmail;

    public String generateRandomFirstName() {
        return faker.name().firstName();
    }

    public String generateRandomLastName() {
        return faker.name().lastName();
    }

    public String generateRandomPassword() {
        savedPassword = faker.internet().password();
        return savedPassword;
    }

    public String generateRandomEmail() {
        savedEmail = faker.internet().emailAddress();
        return savedEmail;
    }

    public String generateRandomPhoneNumber() {
        return faker.phoneNumber().cellPhone();
    }

    public String generateRandomCompany() {
        return faker.company().name();
    }

    public String generateRandomAddress() {
        return faker.address().streetAddress();
    }

    public String generateRandomState() {
        return faker.address().state();
    }

    public String generateRandomCity() {
        return faker.address().city();
    }

    public String generateRandomZipcode() {
        return faker.address().zipCode();
    }

    public String generateRandomMobileNumber() {
        return faker.phoneNumber().cellPhone();
    }

    public String generateSubject() {
        return faker.ancient().toString();
    }
}
