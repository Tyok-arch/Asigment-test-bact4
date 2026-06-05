package utils;

import org.json.JSONObject;

import java.nio.file.Files;
import java.nio.file.Paths;

public class JsonUtils {

    public static String getToken() throws Exception {

        String content = new String(
                Files.readAllBytes(
                        Paths.get(
                                "src/test/resources/json/token.json"
                        )
                )
        );

        JSONObject json = new JSONObject(content);

        return json.getString("token");
    }

    public static int getCategoryId() throws Exception {

        String content = new String(
                Files.readAllBytes(
                        Paths.get(
                                "src/test/resources/json/category.json"
                        )
                )
        );

        JSONObject json = new JSONObject(content);

        return json.getInt("id");
    }

    public static int getActivityId() throws Exception {

        String content = new String(
                Files.readAllBytes(
                        Paths.get(
                                "src/test/resources/json/activity.json"
                        )
                )
        );

        JSONObject json = new JSONObject(content);

        return json.getInt("id");
    }
}