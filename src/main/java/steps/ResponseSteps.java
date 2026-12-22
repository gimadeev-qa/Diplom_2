package steps;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import model.UserModel;

import static org.apache.http.HttpStatus.SC_ACCEPTED;
import static org.apache.http.HttpStatus.SC_OK;
import static org.hamcrest.Matchers.*;

public final class ResponseSteps {

    private ResponseSteps() {
    }

    @Step("Проверить HTTP status, success=false и точное сообщение об ошибке")
    public static void checkError(Response response, int status, String message) {
        response.then()
                .log().ifValidationFails()
                .statusCode(status)
                .body("success", equalTo(false))
                .body("message", equalTo(message));
    }

    @Step("Проверить HTTP 200, данные пользователя и два токена")
    public static void checkUserCreated(Response response, UserModel user) {
        response.then()
                .log().ifValidationFails()
                .statusCode(SC_OK)
                .body("success", equalTo(true))
                .body("user.email", equalTo(user.getEmail().toLowerCase()))
                .body("user.name", equalTo(user.getName()))
                .body("accessToken", startsWith("Bearer "))
                .body("refreshToken", notNullValue());
    }

    @Step("Проверить HTTP 200 и получение токенов при входе")
    public static String checkLogin(Response response, String email) {
        response.then()
                .log().ifValidationFails()
                .statusCode(SC_OK)
                .body("success", equalTo(true))
                .body("user.email", equalTo(email.toLowerCase()))
                .body("accessToken", startsWith("Bearer "))
                .body("refreshToken", notNullValue());

        return response.jsonPath().getString("accessToken");
    }

    @Step("Проверить HTTP 200, success=true, название бургера и номер заказа")
    public static void checkOrderCreated(Response response) {
        response.then()
                .log().ifValidationFails()
                .statusCode(SC_OK)
                .body("success", equalTo(true))
                .body("name", notNullValue())
                .body("order.number", instanceOf(Integer.class))
                .body("order.number", greaterThan(0));
    }

    @Step("Проверить успешное удаление пользователя: HTTP 202 Accepted и success=true")
    public static void checkDeleted(Response response) {
        response.then()
                .log().ifValidationFails()
                .statusCode(SC_ACCEPTED)
                .body("success", equalTo(true));
    }
}