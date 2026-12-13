package utilities;

import java.io.File;

/**
 * Reads test data from a JSON file under {@code src/test/resources/testdata/}.
 * <pre>
 *   TestDataReader data = new TestDataReader("login");      // -> testdata/login.json
 *   String email = data.get("validLogin.email");           // JSON path without "$."
 *   data.set("validData1.email", faker.internet().emailAddress());
 * </pre>
 */
public class TestDataReader {

    public static final String TEST_DATA_DIR = "src/test/resources/testdata/";

    private final String filePath;

    public TestDataReader(String fileName) {
        String name = fileName.endsWith(".json") ? fileName : fileName + ".json";
        this.filePath = TEST_DATA_DIR + name;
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
