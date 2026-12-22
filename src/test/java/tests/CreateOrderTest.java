package tests;

import io.qameta.allure.*;
import io.qameta.allure.junit4.DisplayName;
import model.OrderModel;
import org.junit.Test;

import java.util.Collections;

import static org.apache.http.HttpStatus.SC_BAD_REQUEST;
import static data.ExpectedResponses.INGREDIENTS_MISSING;
import static data.OrderData.INVALID_INGREDIENT_HASH;
import static data.OrderData.VALID_INGREDIENTS;
import static data.UserData.newUser;
import static steps.OrderSteps.createOrder;
import static steps.OrderSteps.createOrderWithoutAuth;
import static steps.ResponseSteps.checkError;
import static steps.ResponseSteps.checkOrderCreated;

@Epic("Stellar Burgers: API")
@Feature("Создание заказа")
public class CreateOrderTest extends BaseApiTest {

    @Test
    @DisplayName("Создание заказа с авторизацией и ингредиентами")
    @Description("Пользователь создаётся через API; ожидаем HTTP 200, название и номер заказа")
    @Story("Создание заказа")
    @Step("Сценарий: Создание заказа с авторизацией и ингредиентами")
    public void orderWithAuthCanBeCreated() {
        String token = data.prepareUser(newUser());

        checkOrderCreated(createOrder(new OrderModel(VALID_INGREDIENTS), token));
    }

    @Test
    @DisplayName("Создание заказа без авторизации")
    @Description("Валидные ингредиенты без заголовка Authorization. Фактически сервер создаёт заказ (HTTP 200); поведение зафиксировано как есть")
    @Story("Создание заказа")
    @Step("Сценарий: Создание заказа без авторизации")
    public void orderWithoutAuthIsProcessed() {
        checkOrderCreated(createOrderWithoutAuth(new OrderModel(VALID_INGREDIENTS)));
    }

    @Test
    @DisplayName("Создание заказа без ингредиентов")
    @Description("Пустой список ингредиентов; проверяем HTTP 400 и точный текст ошибки")
    @Story("Создание заказа")
    @Step("Сценарий: Создание заказа без ингредиентов")
    public void orderWithoutIngredientsIsRejected() {
        String token = data.prepareUser(newUser());
        OrderModel order = new OrderModel(Collections.emptyList());

        checkError(createOrder(order, token), SC_BAD_REQUEST, INGREDIENTS_MISSING);
    }

    @Test
    @DisplayName("Создание заказа с неверным хешем ингредиента")
    @Description("По требованию ожидаем HTTP 400. Сервер возвращает 500: тест падает, это зафиксированный дефект")
    @Story("Создание заказа")
    @Step("Сценарий: Создание заказа с неверным хешем ингредиента")
    public void orderWithInvalidHashIsRejected() {
        String token = data.prepareUser(newUser());
        OrderModel order = new OrderModel(Collections.singletonList(INVALID_INGREDIENT_HASH));

        createOrder(order, token).then()
                .log().ifValidationFails()
                .statusCode(SC_BAD_REQUEST);
    }
}