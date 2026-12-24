package fixtures;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import model.UserCredentialsModel;
import model.UserModel;
import org.junit.runners.model.MultipleFailureException;

import java.util.ArrayList;
import java.util.List;

import static data.ExpectedResponses.*;
import static org.apache.http.HttpStatus.SC_OK;
import static org.apache.http.HttpStatus.SC_UNAUTHORIZED;
import static steps.ResponseSteps.*;
import static steps.UserSteps.*;

public class TestDataFixture {

    private final List<UserModel> users = new ArrayList<>();

    @Step("Запомнить данные пользователя для очистки")
    public void rememberUser(UserModel user) {
        users.add(user);
    }

    @Step("Создать пользователя через API и получить accessToken")
    public String prepareUser(UserModel user) {
        rememberUser(user);
        Response response = createUser(user);
        checkUserCreated(response, user);

        return response.jsonPath().getString("accessToken");
    }

    @Step("Очистить все данные текущего теста")
    public void cleanUp() throws Exception {
        List<Throwable> errors = new ArrayList<>();
        for (UserModel user : users) {
            try {
                cleanupUser(user);
            } catch (RuntimeException | AssertionError error) {
                errors.add(error);
            }
        }
        MultipleFailureException.assertEmpty(errors);
    }

    @Step("Удалить своего пользователя, если он существует, и проверить удаление")
    private void cleanupUser(UserModel user) {
        UserCredentialsModel credentials = new UserCredentialsModel(user.getEmail(), user.getPassword());
        Response response = loginUser(credentials);
        if (response.statusCode() != SC_OK) {
            return;
        }
        String token = checkLogin(response, user.getEmail());
        checkDeleted(deleteUser(token));
        checkUserDeleted(credentials);
    }

    @Step("Проверить, что пользователь удалился: повторный вход невозможен (HTTP 401)")
    private void checkUserDeleted(UserCredentialsModel credentials) {
        checkError(loginUser(credentials), SC_UNAUTHORIZED, LOGIN_INCORRECT);
    }
}