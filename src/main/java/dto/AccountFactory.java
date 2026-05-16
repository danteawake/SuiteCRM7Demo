package dto;

import com.github.javafaker.Faker;

public class AccountFactory {
    public static Account getAccountRecord(String dropdownChoice) {
        Faker faker = new Faker();
        return new Account(
                faker.name().firstName(),
                faker.phoneNumber().phoneNumber(),
                faker.phoneNumber().cellPhone(),
                faker.internet().url(),
                faker.address().streetAddress(),
                faker.address().streetAddress(),
                faker.address().city(),
                faker.address().city(),
                faker.address().state(),
                faker.address().state(),
                dropdownChoice
        );
    }

    public static AccountLombok getAccountLombok(String dropdownChoice) {
        Faker faker = new Faker();
        return new AccountLombok(
                faker.name().firstName(),
                faker.phoneNumber().phoneNumber(),
                faker.phoneNumber().cellPhone(),
                faker.internet().url(),
                faker.address().streetAddress(),
                faker.address().streetAddress(),
                faker.address().city(),
                faker.address().city(),
                faker.address().state(),
                faker.address().state(),
                dropdownChoice
        );
    }
}
