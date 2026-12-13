package com.kabeel.framework.utils;

import com.kabeel.framework.config.ConfigReader;

import java.io.File;

/**
 * Reads test data from a JSON file under {@code testDataDir} (default {@code src/test/resources/testdata/}).
 * <pre>
 *   TestDataReader data = new TestDataReader("login");      // -> testdata/login.json
 *   String email = data.get("validLogin.email");           // JSON path without "$."
 *   data.set("validData1.email", faker.internet().emailAddress());
 * </pre>
 */
public class TestDataReader {

    private final String filePath;

    public TestDataReader(String fileName) {
        String name = fileName.endsWith(".json") ? fileName : fileName + ".json";
        String dir = ConfigReader.testDataDir();
        this.filePath = (dir.endsWith("/") ? dir : dir + "/") + name;
        if (!new File(filePath).exists()) {
            throw new IllegalArgumentException("Test data file not found: " + filePath);
        }
    }

    public String get(String jsonPath) {
        return JsonUtils.getJsonValue(filePath, jsonPath);
    }

    public void set(String jsonPath, String value) {
        JsonUtils.updateJsonValue(filePath, jsonPath, value);
    }

    public String getFilePath() {
        return filePath;
    }
}
