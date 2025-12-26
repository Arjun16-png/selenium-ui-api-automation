package tests.api;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import config.Config;
import io.restassured.RestAssured;
import static io.restassured.RestAssured.given;

public class UserApiTest {

    @BeforeClass
    public void setup(){
        RestAssured.baseURI = Config.apiBaseUrl();
    }

    @Test
    public void getUsers_page2_shouldReturn200_andContainEmail(){
        var res = given()
                .when()
                .get("/users")
                .then()
                .statusCode(200)
                .extract();
        
        String email = res.path("[0].email");
        Assert.assertNotNull(email, "email shouldn't be null");
        Assert.assertTrue(email.contains("@"), "email should look valid: " + email);    
    }

    @Test
    public void createUser_shouldReturn201_andEchoNameJob(){
        var res = given()
                .contentType("application/json")
                .body("{\"title\":\"hello\",\"body\":\"world\",\"userId\":1}")
                .when()
                .post("/posts")
                .then()
                .statusCode(201)
                .extract();
        
        Assert.assertEquals(res.path("title"), "hello");
        Assert.assertEquals(res.path("body"), "world");
        Assert.assertEquals((int) res.path("userId"), 1);
        Assert.assertNotNull(res.path("id"), "id should not be null");

    }

}
