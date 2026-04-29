package base;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import utils.ConfigReader;

public class BaseTest {

    protected RequestSpecification request;

    @BeforeMethod
    public void setup() {
        RestAssured.baseURI = ConfigReader.get("base.url");

        request = RestAssured.given()
                .header("Authorization", "Bearer " + ConfigReader.get("token"))
                .header("Content-Type", "application/json")
                .log().all();
    }

    // GET
    public Response get(String endpoint) {
        return request.get(endpoint);
    }

    // POST
    public Response post(String endpoint, Object body) {
        return request.body(body).post(endpoint);
    }

    // PATCH
    public Response patch(String endpoint, Object body) {
        return request.body(body).patch(endpoint);
    }

    // DELETE
    public Response delete(String endpoint) {
        return request.delete(endpoint);
    }

    // OPTIONS
    public Response options(String endpoint) {
        return request.options(endpoint);
    }

    @AfterMethod
    public void tearDown() {
        System.out.println("Test finished");
    }
}