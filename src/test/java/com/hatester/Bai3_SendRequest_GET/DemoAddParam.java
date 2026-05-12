package com.hatester.Bai3_SendRequest_GET;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;

public class DemoAddParam {
    @Test
    public void testUserByUserName() {
        RequestSpecification request = RestAssured.given();

        request.baseUri("https://api.anhtester.com/api");
        request.basePath("/user");
        request.queryParam("username", "anhtester");

        Response response = request.when().get();

        response.prettyPrint();

        response.then().statusCode(200);
        response.then().statusLine("HTTP/1.1 200 OK");
        response.then().contentType(ContentType.JSON);

        response.then().body("response.username",equalTo("anhtester"));
        response.then().body("response.email",containsString("anhtester@example"));
    }
}
