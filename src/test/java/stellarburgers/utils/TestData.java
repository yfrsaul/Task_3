package stellarburgers.utils;

import stellarburgers.pojo.User;

import java.util.UUID;

public class TestData {

    public static User createUser() {
        String random = UUID.randomUUID().toString().replace("-", "").substring(0, 8);
        return new User(
                "user" + random + "@mail.com",
                "password123",
                "name" + random
        );
    }

    public static User createUserWithShortPassword() {
        String random = UUID.randomUUID().toString().replace("-", "").substring(0, 8);
        return new User(
                "short" + random + "@mail.com",
                "12345",
                "name" + random
        );
    }
}