package com.hatester.Bai4_VerifyResponse;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

import static org.hamcrest.Matchers.*;

public class DemoVerifyUseThenMethod {
    @Test
    public void testVerifyResponseUseThenMethod() {
        RequestSpecification request = RestAssured.given();
        request.baseUri("https://book.anhtester.com/api")
                .accept("application/json");

        String id = "cmk4oseqy01gf7uk1vo6lwsw0"; //ID của book. Gắn vào sau path url luôn

        Response response = request.when().get("/book/" + id);
        response.prettyPrint();

        //Verify kết quả từ response với hàm then()
        response.then().statusCode(200);
        response.then().contentType("application/json");

        //Đối với body thì cần điền cấu trúc theo xpath từ json
        //Hàm equalTo thuộc thư viện org.hamcrest.Matchers
        response.then().body("name", containsString("Tasty Bamboo Chips"));
        response.then().body("description", equalTo("Featuring Potassium-enhanced technology, our Shoes offers unparalleled handy performance"));
        response.then().body("price", equalTo(4083));
        response.then().body("currentPrice", equalTo(4083));
        response.then().body("viewCount", equalTo(7));
        response.then().body("status", equalTo("AVAILABLE"));
        response.then().body("createdAt", containsString("2026-01-08"));
//        response.then().body("updatedAt", containsString("2026-04-18"));

        //Dùng vị trí index để lấy thứ tự phần tử trong JSON body. Tính từ 0
        response.then().body("picture[0].name", equalTo("sample-book-cover_1sf8.jpg"));
        response.then().body("picture[0].path", equalTo("/$book-image/tasty-bamboo-chips-1767830754880-ef24x/sample-book-cover_1sf8.jpg"));
        response.then().body("picture[0].isFile", equalTo(true));
        response.then().body("picture[0].size", equalTo(329524));
        response.then().body("picture[0].type", equalTo("image/jpeg"));
        response.then().body("picture[0].modified", containsString("2026-01-08"));
        response.then().body("picture[0].created", containsString("2026-01-08"));

        response.then().body("auth.name", equalTo("Anh Tester"));
        response.then().body("auth.email", equalTo("anhtester@example.com"));
        response.then().body("auth.avatarUrl", equalTo(""));

        response.then().body("categories[0]", equalTo("Ngày 25122025"));
        response.then().body("promotions", empty());                      //Cách 1
        response.then().body("promotions.size()", equalTo(0));    //Cách 2
    }
}
