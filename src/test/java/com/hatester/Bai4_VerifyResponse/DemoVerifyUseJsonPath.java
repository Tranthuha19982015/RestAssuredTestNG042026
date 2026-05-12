package com.hatester.Bai4_VerifyResponse;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

import static org.hamcrest.Matchers.*;

public class DemoVerifyUseJsonPath {
    @Test
    public void testVerifyResponseUseThenMethod() {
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

        //Muốn lấy giá trị từng key trong JSON body để compare chính xác thì dùng JsonPath
        JsonPath jsonPath = response.jsonPath(); //Lấy nội dụng từ response và Lưu hết body vào đối tượng jsonPath

        //Truy xuất giá trị theo key/đường dẫn xpath theo cấp bậc
        String name = jsonPath.get("name");
        System.out.println("Name: " + name);

        //Dùng Assert của TestNG để verify
        Assert.assertEquals(jsonPath.get("id").toString(), "cmk4oseqy01gf7uk1vo6lwsw0", "Id không tồn tại");

        Assert.assertEquals(name.contains("Tasty Bamboo Chips"), true, "Book Name không tồn tại.");                     //C1
        Assert.assertEquals(name, "Tasty Bamboo Chips 1767830754880-Ef24X", "Book Name không tồn tại.");                //C2

        Assert.assertEquals(jsonPath.get("description").toString(),
                "Featuring Potassium-enhanced technology, our Shoes offers unparalleled handy performance",
                "Description không đúng");

        //Khi lấy trực tiếp giá trị từ jsonPath thì cần toString (hàm get không trả về kiểu dữ liệu cụ thể)
        //và phải chuyển số về sạng chuỗi để so sánh
        Assert.assertEquals(jsonPath.get("price").toString(), "4083", "Price không đúng.");                   //C1
        Assert.assertEquals(Integer.parseInt(jsonPath.get("price").toString()), 4083, "Price không đúng.");   //C2
        Assert.assertEquals(Integer.parseInt(jsonPath.get("currentPrice").toString()), 4083, "Price không đúng.");
        Assert.assertEquals(Integer.parseInt(jsonPath.get("viewCount").toString()), 7, "Price không đúng.");

        Assert.assertEquals(jsonPath.get("status").toString(), "AVAILABLE", "Status không đúng");

        String createdAt = jsonPath.get("createdAt");
        System.out.println("Created at: " + createdAt);
        Assert.assertTrue(createdAt.contains("2026-01-08"), "Created at không đúng");

        String updatedAt = jsonPath.get("updatedAt");
        System.out.println("Updated at: " + updatedAt);
        Assert.assertTrue(updatedAt.contains("2026-05-03"), "Updated at không đúng");

        //Lấy đường dẫn path trong mảng của object "picture" (Index bắt đầu tính từ 0)
        String pictureName = jsonPath.get("picture[0].name");
        System.out.println("Picture name: " + pictureName);
        Assert.assertEquals(pictureName, "sample-book-cover_1sf8.jpg", "Picture name không đúng");

        String picturePath = jsonPath.get("picture[0].path");
        System.out.println("Picture path: " + picturePath);
        Assert.assertEquals(picturePath, "/$book-image/tasty-bamboo-chips-1767830754880-ef24x/sample-book-cover_1sf8.jpg",
                "Picture path không đúng");

        boolean pictureIsFile = jsonPath.get("picture[0].isFile");
        System.out.println("Picture isFile: " + pictureIsFile);
        Assert.assertTrue(pictureIsFile, "Picture isFile không đúng");

        int pictureSize = jsonPath.get("picture[0].size");
        System.out.println("Picture size: " + pictureSize);
        Assert.assertEquals(pictureSize, 329524, "Picture size không đúng");

        String pictureType = jsonPath.get("picture[0].type");
        System.out.println("Picture type: " + pictureType);
        Assert.assertEquals(pictureType, "image/jpeg", "Picture type không đúng");

        String pictureModified = jsonPath.get("picture[0].modified");
        System.out.println("Picture modified: " + pictureModified);
        Assert.assertTrue(pictureModified.contains("2026-01-08"), "Picture modified không đúng");

        String pictureCreated = jsonPath.get("picture[0].created");
        System.out.println("Picture created: " + pictureCreated);
        Assert.assertTrue(pictureCreated.contains("2026-01-08"), "Picture created không đúng");

        Assert.assertEquals(jsonPath.get("auth.name").toString(), "Anh Tester", "Auth name không đúng");
        Assert.assertEquals(jsonPath.get("auth.email").toString(), "anhtester@example.com", "Auth email không đúng");
        Assert.assertEquals(jsonPath.get("auth.avatarUrl").toString(), "", "Auth avatar url không đúng");

        Assert.assertEquals(jsonPath.get("categories[0]").toString(), "Ngày 25122025", "Categories không đúng");

        Assert.assertEquals(jsonPath.getList("promotions").size(), 0, "Promotions không đúng");
        //Cách khác
        //List<?> = list nhưng không quan tâm kiểu bên trong
        //Dùng khi:
        //chỉ check empty/size
        //không cần đọc phần tử
        List<?> promotions = jsonPath.getList("promotions");
        Assert.assertTrue(promotions.isEmpty(), "Promotions không phải empty");
    }
}
