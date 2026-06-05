package tests;

import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.annotations.Test;
import utils.ConfigReader;
import utils.JsonUtils;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;

import static io.restassured.RestAssured.given;

public class SportActivityTest {

    @Test(priority = 1)
    public void createSportActivity() throws Exception {

        int categoryId = JsonUtils.getCategoryId();

        JSONObject body = new JSONObject();

        body.put("sport_category_id", categoryId);
        body.put("city_id", 3172);
        body.put("title", "Automation Test");
        body.put("description", "Created by Rest Assured");
        body.put("slot", 10);
        body.put("price", 50000);
        body.put("address", "Jakarta Timur");

        body.put(
                "activity_date",
                LocalDate.now().plusDays(7).toString()
        );

        body.put("start_time", "09:00");
        body.put("end_time", "10:00");
        body.put("map_url", "https://maps.google.com");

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
                                        + "/api/v1/sport-activities/create"
                        )
                        .then()
                        .statusCode(200)
                        .extract()
                        .response();

        System.out.println(response.asPrettyString());

        int activityId =
                response.jsonPath().getInt("result.id");

        JSONObject json = new JSONObject();
        json.put("id", activityId);

        Files.write(
                Paths.get(
                        "src/test/resources/json/activity.json"
                ),
                json.toString(4).getBytes()
        );

        System.out.println(
                "Activity ID Saved : "
                        + activityId
        );
    }

    @Test(priority = 2)
    public void updateSportActivity() throws Exception {

        int activityId = JsonUtils.getActivityId();

        JSONObject body = new JSONObject();

        body.put(
                "sport_category_id",
                JsonUtils.getCategoryId()
        );

        body.put("city_id", 3172);
        body.put("title", "Updated Automation Test");
        body.put("description", "Updated by Rest Assured");
        body.put("slot", 20);
        body.put("price", 75000);
        body.put("address", "Jakarta Selatan");

        body.put(
                "activity_date",
                LocalDate.now().plusDays(10).toString()
        );

        body.put("start_time", "10:00");
        body.put("end_time", "11:00");
        body.put("map_url", "https://maps.google.com");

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
                                        + "/api/v1/sport-activities/update/"
                                        + activityId
                        )
                        .then()
                        .statusCode(200)
                        .extract()
                        .response();

        System.out.println(response.asPrettyString());
    }

    @Test(priority = 3)
    public void deleteSportActivity() throws Exception {

        int activityId = JsonUtils.getActivityId();

        Response response =
                given()
                        .header(
                                "Authorization",
                                "Bearer " + JsonUtils.getToken()
                        )
                        .when()
                        .delete(
                                ConfigReader.get("base.url")
                                        + "/api/v1/sport-activities/delete/"
                                        + activityId
                        )
                        .then()
                        .statusCode(200)
                        .extract()
                        .response();

        System.out.println(response.asPrettyString());
    }
}