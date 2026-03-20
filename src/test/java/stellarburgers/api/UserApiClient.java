package stellarburgers.api;

import io.qameta.allure.Step;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.response.Response;
import stellarburgers.pojo.User;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static stellarburgers.utils.Urls.*;

public class UserApiClient {

    @Step("Создать пользователя через API")
    public Response createUser(User user) {
        return given()
                .baseUri(BASE_URL)
                .filter(new AllureRestAssured())
                .header("Content-type", "application/json")
                .body(user)
                .post(REGISTER_API);
    }

    @Step("Авторизовать пользователя через API")
    public Response loginUser(User user) {
        Map<String, String> body = new HashMap<>();
        body.put("email", user.getEmail());
        body.put("password", user.getPassword());

        return given()
                .baseUri(BASE_URL)
                .filter(new AllureRestAssured())
                .header("Content-type", "application/json")
                .body(body)
                .post(LOGIN_API);
    }

    @Step("Удалить пользователя через API")
    public void deleteUser(String token) {
        given()
                .baseUri(BASE_URL)
                .filter(new AllureRestAssured())
                .header("Authorization", token)
                .delete(USER_API);
    }
}