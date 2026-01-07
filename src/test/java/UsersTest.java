import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasSize;

public class UsersTest extends BaseTest {

    @Test
    @DisplayName("Проверка списка пользователей по умолчанию")
    public void defaultUserListTest() {
        given()
                .log().uri()
                .when()
                .get("/users")
                .then()
                .log().status()
                .statusCode(200)
                .body("page", equalTo(1))
                .body("total_pages", equalTo(2))
                .body("data", hasSize(6));
    }

    @Test
    @DisplayName("Получение второй страницы списка пользователей")
    public void gettingTheSecondPageOfTheUserListTest() {
        given()
                .log().uri()
                .queryParam("page", "2")
                .when()
                .get("/users")
                .then()
                .log().status()
                .statusCode(200)
                .body("page", equalTo(2))
                .body("total_pages", equalTo(2))
                .body("data", hasSize(6));
    }

    @Test
    @DisplayName("Запрос 12 пользователей на одной странице")
    public void twentyUserRequestsOnOnePageTest() {
        given()
                .log().uri()
                .queryParam("per_page", "12")
                .when()
                .get("/users")
                .then()
                .log().status()
                .statusCode(200)
                .body("page", equalTo(1))
                .body("total_pages", equalTo(1))
                .body("data", hasSize(12));
    }

    @Test
    @DisplayName("Запрос несуществующей страницы")
    public void nonExistentPageTest() {
        given()
                .log().uri()
                .queryParam("page", "10")
                .when()
                .get("/users")
                .then()
                .log().status()
                .statusCode(200)
                .body("page", equalTo(10))
                .body("total_pages", equalTo(2))
                .body("data", hasSize(0));
    }

    @Test
    @DisplayName("Запрос несуществующего пользователя")
    public void nonExistentUserTest() {
        given()
                .log().uri()
                .when()
                .get("/users/999")
                .then()
                .log().status()
                .statusCode(404);
    }

    @Test
    @DisplayName("Проверка удаления пользователя по id")
    public void deleteUsersIdTest() {
        given()
                .log().uri()
                .when()
                .delete("/users/6")
                .then()
                .log().status()
                .statusCode(204);
    }
}
