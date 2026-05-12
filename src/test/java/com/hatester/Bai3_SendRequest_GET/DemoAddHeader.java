package com.hatester.Bai3_SendRequest_GET;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class DemoAddHeader {
    @Test
    public void testAddHeader() {
        //Khai báo đối tượng request
        RequestSpecification request = RestAssured.given();

        request.baseUri("https://api.anhtester.com/api");
        request.basePath("/users");
        //Add header theo yêu cầu, với cú pháp (key,value)
        request.header("accept", "application/json");
//        request.header("","");
//        request.accept("application/json");

        //Khai báo đối tượng response
        Response response = request.when().get();

        response.prettyPrint();

        response.then().statusCode(200);
    }
}
