package tests;

import io.qameta.allure.*;
import io.qameta.allure.junit4.DisplayName;
import model.UserCredentialsModel;
import model.UserModel;
import org.junit.Before;
import org.junit.Test;

import static data.ExpectedResponses.LOGIN_INCORRECT;
import static org.apache.http.HttpStatus.SC_UNAUTHORIZED;
import static data.UserData.newUser;
import static steps.ResponseSteps.checkError;
import static steps.ResponseSteps.checkLogin;
import static steps.UserSteps.loginUser;

@Epic("Stellar Burgers: API")
@Feature("Логин пользователя")
public class LoginUserTest extends BaseApiTest {

    private UserModel user;
    private UserCredentialsModel credentials;

    @Before
    @Step("Создать тестового пользователя и подготовить данные для авторизации")
    public void setUpUser() {
        user = newUser();
        data.prepareUser(user);

        credentials = new UserCredentialsModel(user.getEmail(), user.getPassword());
    }

    @Test
    @DisplayName("Пользователь может авторизоваться")
    @Description("Авторизуем существующего пользователя, проверяем HTTP 200, email и два токена")
    @Story("Логин пользователя")
    @Step("Сценарий: Пользователь может авторизоваться")
    public void userCanLogin() {
        checkLogin(loginUser(credentials), user.getEmail());
    }

    @Test
    @DisplayName("Авторизация: неверный Email")
    @Description("Меняем только email у данных существующего пользователя; ожидаем HTTP 401")
    @Story("Логин пользователя")
    @Step("Сценарий: Авторизация: неверный Email")
    public void wrongEmailIsRejected() {
        credentials.setEmail("wrong_" + user.getEmail());

        checkError(loginUser(credentials), SC_UNAUTHORIZED, LOGIN_INCORRECT);
    }

    @Test
    @DisplayName("Авторизация: неверный Password")
    @Description("Меняем только пароль у данных существующего пользователя; ожидаем HTTP 401")
    @Story("Логин пользователя")
    @Step("Сценарий: Авторизация: неверный Password")
    public void wrongPasswordIsRejected() {
        credentials.setPassword(user.getPassword() + "_wrong");

        checkError(loginUser(credentials), SC_UNAUTHORIZED, LOGIN_INCORRECT);
    }

    @Test
    @DisplayName("Авторизация: неверные Email и Password")
    @Description("Передаём логин и пароль несуществующего пользователя; ожидаем HTTP 401")
    @Story("Логин пользователя")
    @Step("Сценарий: Авторизация: неверные Email и Password")
    public void wrongEmailAndPasswordAreRejected() {
        UserModel unknown = newUser();
        UserCredentialsModel unknownCredentials = new UserCredentialsModel(unknown.getEmail(), unknown.getPassword());

        checkError(loginUser(unknownCredentials), SC_UNAUTHORIZED, LOGIN_INCORRECT);
    }
}