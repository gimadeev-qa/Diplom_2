package tests;

import io.qameta.allure.*;
import io.qameta.allure.junit4.DisplayName;
import model.UserModel;
import org.junit.Test;

import static data.ExpectedResponses.*;
import static data.UserData.newUser;
import static steps.ResponseSteps.checkError;
import static steps.ResponseSteps.checkUserCreated;
import static steps.UserSteps.createUser;
import static org.apache.http.HttpStatus.SC_FORBIDDEN;

@Epic("Stellar Burgers: API")
@Feature("Создание пользователя")
public class CreateUserTest extends BaseApiTest {

    @Test
    @DisplayName("Создание уникального пользователя")
    @Description("Ожидаем HTTP 200, success=true, данные пользователя и два токена; пользователь удаляется после теста")
    @Story("Создание пользователя")
    @Step("Сценарий: Создание уникального пользователя")
    public void userCanBeCreated() {
        UserModel user = newUser();
        data.rememberUser(user);

        checkUserCreated(createUser(user), user);
    }

    @Test
    @DisplayName("Нельзя создать двух одинаковых пользователей")
    @Description("Создаём пользователя, повторяем тот же запрос и проверяем HTTP 403 и текст ошибки")
    @Story("Создание пользователя")
    @Step("Сценарий: Нельзя создать двух одинаковых пользователей")
    public void duplicateUserIsRejected() {
        UserModel user = newUser();
        data.prepareUser(user);

        checkError(createUser(user), SC_FORBIDDEN, DUPLICATE_USER);
    }

    @Test
    @DisplayName("Создание: Email отсутствует")
    @Description("Проверяем HTTP 403 и точный текст ошибки")
    @Story("Создание пользователя")
    @Step("Сценарий: Создание: Email отсутствует")
    public void createWithoutEmailMissing() {
        UserModel user = newUser();
        user.setEmail(null);

        checkError(createUser(user), SC_FORBIDDEN, CREATE_MISSING);
    }

    @Test
    @DisplayName("Создание: Password отсутствует")
    @Description("Проверяем HTTP 403 и точный текст ошибки")
    @Story("Создание пользователя")
    @Step("Сценарий: Создание: Password отсутствует")
    public void createWithoutPasswordMissing() {
        UserModel user = newUser();
        user.setPassword(null);

        checkError(createUser(user), SC_FORBIDDEN, CREATE_MISSING);
    }

    @Test
    @DisplayName("Создание: Name отсутствует")
    @Description("Проверяем HTTP 403 и точный текст ошибки")
    @Story("Создание пользователя")
    @Step("Сценарий: Создание: Name отсутствует")
    public void createWithoutNameMissing() {
        UserModel user = newUser();
        user.setName(null);

        checkError(createUser(user), SC_FORBIDDEN, CREATE_MISSING);
    }
}