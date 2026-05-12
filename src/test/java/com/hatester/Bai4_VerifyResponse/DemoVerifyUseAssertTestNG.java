package com.hatester.Bai4_VerifyResponse;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DemoVerifyUseAssertTestNG {
    @Test
    public void testVerifyResponseUseAssertTestNG() {
        RequestSpecification request = RestAssured.given();
        request.baseUri("https://book.anhtester.com/api")
                .accept("application/json");

        String id = "cmk4oseqy01gf7uk1vo6lwsw0"; //ID của book. Gắn vào sau path url luôn

        Response response = request.when().get("/book/" + id);
        response.prettyPrint();

        //Verify kết quả từ response với Assert trong TestNG
        //Dùng class Assert chấm gọi 2 hàm chính là assertEquals và assertTrue
        Assert.assertEquals(response.getStatusCode(), 200, "Status code chưa đúng.");
        Assert.assertEquals(response.getContentType(), "application/json", "Content Type chưa ");

        //Khi lấy kết quả trong body thì cần dùng đối tượng class ResponseBody để lấy hết về kiểu String
        //Khi đó chỉ có thể dùng hàm contains để so sánh chứa, vì không lấy được từng giá trị của từng key
        ResponseBody body = response.getBody();
        Assert.assertTrue(body.asString().contains("id"), "Trường id không tồn tại");
        Assert.assertTrue(body.asString().contains("cmk4oseqy01gf7uk1vo6lwsw0"), "Giá trị id không tồn tại");

        Assert.assertEquals(body.asString().contains("name"), true, "Trường book name không tồn tại");
        //        Assert.assertTrue(body.asString().contains("name"),"Trường book name không tồn tại");
        Assert.assertEquals(body.asString().contains("Tasty Bamboo Chips 1767830754880-Ef24X"), true,
                "Giá trị name không tồn tại");

        Assert.assertTrue(body.asString().contains("description"), "Trường description không tồn tại");
        Assert.assertTrue(body.asString().contains("Featuring Potassium-enhanced technology, our Shoes offers unparalleled handy performance"),
                "Giá trị description không tồn tại");

        Assert.assertTrue(body.asString().contains("price"), "Trường price không tồn tại");
        Assert.assertTrue(body.asString().contains("4083"), "Giá trị price không tồn tại");

        Assert.assertTrue(body.asString().contains("currentPrice"), "Trường currentPrice không tồn tại");
        Assert.assertTrue(body.asString().contains("4083"), "Giá trị currentPrice không tồn tại");

        Assert.assertTrue(body.asString().contains("viewCount"), "Trường viewCount không tồn tại");
        Assert.assertTrue(body.asString().contains("5"), "Giá trị viewCount không tồn tại");

        Assert.assertTrue(body.asString().contains("status"), "Trường status không tồn tại");
        Assert.assertTrue(body.asString().contains("AVAILABLE"), "Giá trị status không tồn tại");

        Assert.assertTrue(body.asString().contains("createdAt"), "Trường createdAt không tồn tại");
        Assert.assertTrue(body.asString().contains("2026-01-08"), "Giá trị createdAt không tồn tại");

        Assert.assertTrue(body.asString().contains("updatedAt"), "Trường updatedAt không tồn tại");
        Assert.assertTrue(body.asString().contains("2026-05-03"), "Giá trị updatedAt không tồn tại");

        //Muốn lấy giá trị từng key trong JSON body để compare chính xác thì
        //phải dùng hàm then() hoặc thư viện JsonPath
    }
}
