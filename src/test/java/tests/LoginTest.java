package tests;

import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.annotations.Test;
import utils.ConfigReader;
import utils.ExcelReader;

import java.io.FileWriter;

import static io.restassured.RestAssured.given;

public class LoginTest {

    @Test(priority = 1)
    public void loginTest() throws Exception {

        JSONObject body = new JSONObject();

        body.put("email", ConfigReader.get("email"));
        body.put("password", ConfigReader.get("password"));

        Response response =
                given()
                        .header("Content-Type", "application/json")
                        .body(body.toString())
                        .when()
                        .post(ConfigReader.get("base.url") + "/api/v1/login")
                        .then()
                        .statusCode(200)
                        .extract()
                        .response();

        String token =
                response.jsonPath().getString("data.token");

        JSONObject tokenJson = new JSONObject();
        tokenJson.put("token", token);

        FileWriter writer =
                new FileWriter("src/test/resources/json/token.json");

        writer.write(tokenJson.toString(4));
        writer.close();

        System.out.println("TOKEN : " + token);
    }

    @Test(priority = 2)
    public void loginSuccessFromExcel() throws Exception {

        String email =
                ExcelReader.getCellData(
                        "src/test/resources/data/testcase.xlsx",
                        "Sheet1",
                        1,
                        0
                );

        String password =
                ExcelReader.getCellData(
                        "src/test/resources/data/testcase.xlsx",
                        "Sheet1",
                        1,
                        1
                );

        JSONObject body = new JSONObject();

        body.put("email", email);
        body.put("password", password);

        Response response =
                given()
                        .header("Content-Type", "application/json")
                        .body(body.toString())
                        .when()
                        .post(ConfigReader.get("base.url") + "/api/v1/login")
                        .then()
                        .statusCode(200)
                        .extract()
                        .response();

        System.out.println(response.asPrettyString());
    }

    @Test(priority = 3)
    public void loginFailedFromExcel() throws Exception {

        String email =
                ExcelReader.getCellData(
                        "src/test/resources/data/testcase.xlsx",
                        "Sheet1",
                        2,
                        0
                );

        String password =
                ExcelReader.getCellData(
                        "src/test/resources/data/testcase.xlsx",
                        "Sheet1",
                        2,
                        1
                );

        JSONObject body = new JSONObject();

        body.put("email", email);
        body.put("password", password);

        Response response =
                given()
                        .header("Content-Type", "application/json")
                        .body(body.toString())
                        .when()
                        .post(ConfigReader.get("base.url") + "/api/v1/login")
                        .then()
                        .extract()
                        .response();

        System.out.println(response.asPrettyString());
    }
}