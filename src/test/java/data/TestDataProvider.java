package data;

import org.testng.annotations.DataProvider;

public class TestDataProvider {

    @DataProvider(name = "repoData")
    public Object[][] repoData() {
        return new Object[][] {
                {"test-repo-1", "desc1"},
                {"test-repo-2", "desc2"}
        };
    }
}