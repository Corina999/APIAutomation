package utils;

import java.util.UUID;

public class DataGenerator {

    public static String generateRepoName() {
        return "repo-" + UUID.randomUUID();
    }
}