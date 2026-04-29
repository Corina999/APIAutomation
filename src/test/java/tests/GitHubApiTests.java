package tests;

import base.BaseTest;
import dto.RepoDTO;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.DataGenerator;
import utils.LoggerUtil;
import data.TestDataProvider;

import static org.hamcrest.Matchers.containsString;

public class GitHubApiTests extends BaseTest {

    String repoName;

    // CREATE
    @Test(priority = 1)
    public void createRepoTest() {

        repoName = DataGenerator.generateRepoName();

        RepoDTO repo = new RepoDTO(repoName, "test repo", false);

        Response response = post("/user/repos", repo);

        LoggerUtil.log.info("Created repo: " + repoName);

        Assert.assertEquals(response.statusCode(), 201);
    }

    // GET
    @Test(priority = 2, dependsOnMethods = "createRepoTest")
    public void getRepoTest() {

        Response response = get("/repos/Corina999/" + repoName);

        Assert.assertEquals(response.statusCode(), 200);

        // deserialization (CERINȚĂ IMPORTANTĂ)
        RepoDTO repo = response.as(RepoDTO.class);
    }

    // UPDATE
    @Test(priority = 3, dependsOnMethods = "createRepoTest")
    public void updateRepoTest() {

        RepoDTO repo = new RepoDTO(repoName, "updated repo", false);

        Response response = patch("/repos/Corina999/" + repoName, repo);

        Assert.assertEquals(response.statusCode(), 200);
    }

    // DELETE
    @Test(priority = 4, dependsOnMethods = "createRepoTest")
    public void deleteRepoTest() {

        Response response = delete("/repos/Corina999/" + repoName);

        Assert.assertEquals(response.statusCode(), 204);
    }

    // NEGATIVE TEST
    @Test(priority = 5)
    public void negativeTest() {

        Response response = get("/repos/Corina999/" + repoName);

        Assert.assertEquals(response.statusCode(), 404);
    }

    // HEADERS TEST
    @Test(priority = 6)
    public void headersTest() {

        Response response = get("/users/Corina999");

        response.then()
                .statusCode(200)
                .header("Content-Type", containsString("application/json"));
    }

    // OPTIONS TEST
    @Test(priority = 7)
    public void optionsTest() {

        Response response = options("/users/Corina999");

        Assert.assertTrue(response.statusCode() == 200 || response.statusCode() == 204);
    }

    // DATAPROVIDER TEST
    @Test(dataProvider = "repoData", dataProviderClass = TestDataProvider.class)
    public void createRepoWithDataProvider(String name, String desc) {

        RepoDTO repo = new RepoDTO(name, desc, false);

        Response response = post("/user/repos", repo);

        Assert.assertEquals(response.statusCode(), 201);

        delete("/repos/Corina999/" + name);
    }

    // LOGGING TEST
    @Test(priority = 9)
    public void loggingTest() {

        LoggerUtil.log.info("Starting logging test");

        Response response = get("/users/Corina999");

        LoggerUtil.log.info("Status code: " + response.statusCode());

        Assert.assertEquals(response.statusCode(), 200);
    }

    // NEGATIVE AUTH TEST
    @Test(priority = 10)
    public void negativeHeaderTest() {

        Response response = request
                .header("Authorization", "invalid_token")
                .get("/user");

        Assert.assertEquals(response.statusCode(), 401);
    }
}