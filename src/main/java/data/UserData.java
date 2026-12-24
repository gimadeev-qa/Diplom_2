package data;

import com.github.javafaker.Faker;
import model.UserModel;

import java.util.UUID;

public final class UserData {

    private static final Faker USER = new Faker();

    public static final String USER_CREATE_PATH = "/api/auth/register";
    public static final String USER_LOGIN_PATH = "/api/auth/login";
    public static final String USER_PATH = "/api/auth/user";

    private UserData() {
    }

    public static UserModel newUser() {
        return new UserModel(
                "student_" + UUID.randomUUID() + "@yandex.ru",
                USER.regexify("[A-Za-z0-9]{12}"),
                USER.name().firstName()
        );
    }
}