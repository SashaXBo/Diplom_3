package com.stellarburgers.api;

import com.google.gson.JsonObject;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.qameta.allure.Step;

import java.util.UUID;

public class AuthApiHelper {
    private static final String BASE_URL = "https://stellarburgers.education-services.ru/api";
    private static final String REGISTER_ENDPOINT = "/auth/register";
    private static final String LOGIN_ENDPOINT = "/auth/login";

    @Step("Создаю тестового пользователя через API")
    public static String createTestUser() {
        String email = "test_" + UUID.randomUUID().toString().substring(0, 8) + "@example.com";
        String password = "password123";
        String name = "Test User";

        JsonObject requestBody = new JsonObject();
        requestBody.addProperty("email", email);
        requestBody.addProperty("password", password);
        requestBody.addProperty("name", name);

        Response response = RestAssured
                .given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .body(requestBody.toString())
                .post(REGISTER_ENDPOINT);

        if (response.statusCode() == 200 || response.statusCode() == 201) {
            return email;
        }
        throw new RuntimeException("Failed to create test user: " + response.statusCode());
    }

    @Step("Получаю токен пользователя через API")
    public static String getAuthToken(String email, String password) {
        JsonObject requestBody = new JsonObject();
        requestBody.addProperty("email", email);
        requestBody.addProperty("password", password);

        Response response = RestAssured
                .given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .body(requestBody.toString())
                .post(LOGIN_ENDPOINT);

        if (response.statusCode() == 200) {
            return response.jsonPath().getString("accessToken");
        }
        throw new RuntimeException("Failed to get auth token: " + response.statusCode());
    }

    @Step("Удаляю пользователя через API")
    public static void deleteTestUser(String token) {
        try {
            RestAssured
                    .given()
                    .baseUri(BASE_URL)
                    .header("Authorization", token)
                    .delete("/auth/user");
        } catch (Exception e) {
            // Ignore delete errors
        }
    }
}
