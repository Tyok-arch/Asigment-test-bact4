package tests;

import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.annotations.Test;
import utils.ConfigReader;
import utils.JsonUtils;

import java.io.FileWriter;

import static io.restassured.RestAssured.given;

public class CategoryTest {

    @Test(priority = 1)
    public void createCategory() throws Exception {

        JSONObject body = new JSONObject();

        body.put(
                "name",
                "category" + System.currentTimeMillis()
        );

        Response response =
                given()
                        .header(
                                "Authorization",
                                "Bearer " + JsonUtils.getToken()
                        )
                        .header(
                                "Content-Type",
                                "application/json"
                        )
                        .body(body.toString())
                        .when()
                        .post(
                                ConfigReader.get("base.url")
                                        + "/api/v1/sport-categories/create"
                        )
                        .then()
                        .statusCode(200)
                        .extract()
                        .response();

        int categoryId =
                response.jsonPath().getInt("result.id");

        JSONObject categoryJson =
                new JSONObject();

        categoryJson.put(
                "id",
                categoryId
        );

        FileWriter writer =
                new FileWriter(
                        "src/test/resources/json/category.json"
                );

        writer.write(
                categoryJson.toString(4)
        );

        writer.close();

        System.out.println(response.asPrettyString());

        System.out.println(
                "Category ID Saved : "
                        + categoryId
        );
    }

    @Test(priority = 2)
    public void getCategories() throws Exception {

        Response response =
                given()
                        .header(
                                "Authorization",
                                "Bearer " + JsonUtils.getToken()
                        )
                        .when()
                        .get(
                                ConfigReader.get("base.url")
                                        + "/api/v1/sport-categories"
                        )
                        .then()
                        .statusCode(200)
                        .extract()
                        .response();

        System.out.println(response.asPrettyString());
    }

    @Test(priority = 3)
    public void updateCategory() throws Exception {

        JSONObject body = new JSONObject();

        body.put(
                "name",
                "updated-category"
        );

        Response response =
                given()
                        .header(
                                "Authorization",
                                "Bearer " + JsonUtils.getToken()
                        )
                        .header(
                                "Content-Type",
                                "application/json"
                        )
                        .body(body.toString())
                        .when()
                        .post(
                                ConfigReader.get("base.url")
                                        + "/api/v1/sport-categories/update/"
                                        + JsonUtils.getCategoryId()
                        )
                        .then()
                        .statusCode(200)
                        .extract()
                        .response();

        System.out.println(response.asPrettyString());
    }

    @Test(priority = 4)
    public void deleteCategory() throws Exception {

        Response response =
                given()
                        .header(
                                "Authorization",
                                "Bearer " + JsonUtils.getToken()
                        )
                        .when()
                        .delete(
                                ConfigReader.get("base.url")
                                        + "/api/v1/sport-categories/delete/"
                                        + JsonUtils.getCategoryId()
                        )
                        .then()
                        .statusCode(200)
                        .extract()
                        .response();

        System.out.println(response.asPrettyString());
    }
}