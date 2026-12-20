package steps;

import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import model.OrderModel;

import static data.OrderData.ORDERS_PATH;

public final class OrderSteps {

    private OrderSteps() {
    }

    @Step("Создать заказ с авторизацией: POST /api/orders")
    public static Response createOrder(OrderModel order, String accessToken) {
        return RestAssured.given()
                .spec(ApiSpecification.request())
                .header("Authorization", accessToken)
                .body(order)
                .post(ORDERS_PATH);
    }

    @Step("Создать заказ без авторизации: POST /api/orders")
    public static Response createOrderWithoutAuth(OrderModel order) {
        return RestAssured.given()
                .spec(ApiSpecification.request())
                .body(order)
                .post(ORDERS_PATH);
    }
}