package steps;

import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import model.UserCredentialsModel;
import model.UserModel;

import static data.UserData.*;

public final class UserSteps {

    private UserSteps() {
    }

    @Step("Создать пользователя: POST /api/auth/register")
    public static Response createUser(UserModel user) {
        return RestAssured.given()
                .spec(ApiSpecification.request())
                .body(user)
                .post(USER_CREATE_PATH);
    }

    @Step("Авторизовать пользователя: POST /api/auth/login")
    public static Response loginUser(UserCredentialsModel credentials) {
        return RestAssured.given()
                .spec(ApiSpecification.request())
                .body(credentials)
                .post(USER_LOGIN_PATH);
    }

    @Step("Удалить пользователя: DELETE /api/auth/user")
    public static Response deleteUser(String accessToken) {
        return RestAssured.given()
                .spec(ApiSpecification.request())
                .header("Authorization", accessToken)
                .delete(USER_PATH);
    }
}