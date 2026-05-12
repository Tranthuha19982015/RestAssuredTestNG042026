package com.hatester.Bai5_POST_Method;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class DemoPostMethod {
    @Test
    public void testLoginUser() {
        RequestSpecification request = given();
        request.baseUri("https://api.anhtester.com/api")
                .accept("application/json")
                .contentType("application/json")
                .body("{\n" +
                        "  \"username\": \"anhtester\",\n" +
                        "  \"password\": \"Demo@123\"\n" +
                        "}");

        //Thực hiện phương thức post() để gửi dữ liệu đi
        Response response = request.when().post("/login");

        response.prettyPrint();
        response.then().statusCode(200);

        //Lấy giá trị token để check những API cần token (authorized)
        String token = response.getBody().path("token");
        System.out.println(token);
    }

    @Test
    public void testRegisterUser() {
        String username = "hatest14";
        String firstName = "Ha";
        String lastName = "James";
        String password = "Demo@123";
        String phone = "0912345678";
        int userStatus = 1;

        RequestSpecification request = given();
        request.baseUri("https://api.anhtester.com/api")
                .accept("application/json")
                .contentType("application/json")
                .body("{\n" +
                        "  \"username\": \"" + username + "\",\n" +
                        "  \"firstName\": \"" + firstName + "\",\n" +
                        "  \"lastName\": \"" + lastName + "\",\n" +
                        "  \"email\": \"" + username + "@email.com\",\n" +
                        "  \"password\": \"" + password + "\",\n" +
                        "  \"phone\": \"" + phone + "\",\n" +
                        "  \"userStatus\": 1\n" +
                        "}");

        //Thực hiện phương thức post() để gửi dữ liệu đi
        Response response = request.when().post("/register");
        response.prettyPrint();

        response.then().statusCode(200);

        //Verify Response
        //Cach 1
        ResponseBody responseBody = response.getBody();

        Assert.assertEquals(responseBody.path("message"), "Success", "The message not match.");
        Assert.assertEquals(responseBody.path("response.username"), username, "The username not match.");
        Assert.assertEquals(responseBody.path("response.firstName"), firstName, "The firstName not match.");
        Assert.assertEquals(responseBody.path("response.lastName"), lastName, "The lastName not match.");
        Assert.assertEquals(responseBody.path("response.email"), username + "@email.com", "The email not match.");

        //check field password không nằm trong response trả về
        Assert.assertFalse(response.jsonPath().getMap("response").containsKey("password"), "Password field should not exist in response.");

        Assert.assertEquals(responseBody.path("response.phone"), phone, "The phone not match.");
        Assert.assertEquals(Integer.parseInt(responseBody.path("response.userStatus").toString()), userStatus, "The userStatus not match.");
        Assert.assertTrue(responseBody.path("response.id").toString().length() > 0, "The id is null.");


        //Cach 2
        JsonPath jsonPath = response.jsonPath();

        Assert.assertEquals(jsonPath.get("message").toString(), "Success", "The message not match.");
        Assert.assertEquals(jsonPath.get("response.username").toString(), username, "The username not match.");
        Assert.assertEquals(jsonPath.get("response.firstName").toString(), firstName, "The firstName not match.");
        Assert.assertEquals(jsonPath.get("response.lastName").toString(), lastName, "The lastName not match.");
        Assert.assertEquals(jsonPath.get("response.email").toString(), username + "@email.com", "The email not match.");

        //check field password không tồn tại trong response OR có tồn tại nhưng dạng password:null
        Assert.assertNull(jsonPath.get("response.password"), "The password is exist.");

        //check field password không nằm trong response trả về
        Assert.assertFalse(response.jsonPath().getMap("response").containsKey("password"), "Password field should not exist in response.");

        Assert.assertEquals(jsonPath.get("response.phone").toString(), phone, "The phone not match.");
        Assert.assertEquals(Integer.parseInt(jsonPath.get("response.userStatus").toString()), userStatus, "The userStatus not match.");
        Assert.assertTrue(jsonPath.get("response.id").toString().length() > 0, "The id is null.");
    }
}
