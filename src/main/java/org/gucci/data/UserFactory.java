package org.gucci.data;

import org.gucci.data.mockDataService.MockDataService;
import org.gucci.entities.User;
import org.gucci.enums.Country;

public class UserFactory {
    static MockDataService mockDataService = new MockDataService();
    private UserFactory(){

    }

    public static User createDefaultUser(){
        return User.builder()
                .title("Mr")
                .name(mockDataService.generateRandomFirstName())
                .firstName(mockDataService.generateRandomFirstName())
                .lastName(mockDataService.generateRandomLastName())
                .email(mockDataService.generateRandomEmail())
                .password(mockDataService.generateRandomPassword())
                .dateOfBirth("19/May/1999")
                .company(mockDataService.generateRandomCompany())
                .address1(mockDataService.generateRandomAddress())
                .address2(mockDataService.generateRandomAddress())
                .country(Country.CANADA)
                .state(mockDataService.generateRandomState())
                .city(mockDataService.generateRandomCity())
                .zipcode(mockDataService.generateRandomZipcode())
                .mobile_number(mockDataService.generateRandomMobileNumber())
                .build();
    }
}
