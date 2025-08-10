package utils;

import com.github.javafaker.Faker;

public class FakerUtils {
    private static final Faker faker = new Faker();
    
    public static String getRandomUsername() {
        return faker.name().username();
    }
    
    public static String getRandomEmail() {
        return faker.internet().emailAddress();
    }
    
    public static String getRandomCity() {
        return faker.address().city();
    }
    
    public static String getRandomPassword() {
        return faker.internet().password();
    }
}