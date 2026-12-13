package com.kabeel.framework.utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParser;
import com.jayway.jsonpath.JsonPath;
import com.jayway.jsonpath.PathNotFoundException;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * Raw JSON helpers. Prefer {@link TestDataReader} in tests.
 * Paths use JsonPath dot notation without the leading "$." (e.g. "validLogin.email").
 */
public final class JsonUtils {

    private JsonUtils() {
    }

    /** @return the value as a String, or "" if the file or key does not exist */
    public static String getJsonValue(String jsonFilename, String field) {
        try (Reader reader = new FileReader(jsonFilename)) {
            Object jsonData = new Gson().fromJson(reader, Object.class);
            Object value = JsonPath.read(jsonData, "$." + field);
            return value != null ? String.valueOf(value) : "";
        } catch (PathNotFoundException e) {
            Log.warn("Key '" + field + "' not found in " + jsonFilename);
            return "";
        } catch (IOException e) {
            Log.error("Could not read " + jsonFilename + ": " + e.getMessage());
            return "";
        }
    }

    /** Sets (or creates) the value at jsonPath and rewrites the file pretty-printed. */
    public static void updateJsonValue(String jsonFilename, String jsonPath, String newValue) {
        try {
            String content = Files.readString(Paths.get(jsonFilename));
            String updated = JsonPath.parse(content).set("$." + jsonPath, newValue).jsonString();
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            try (Writer writer = new FileWriter(jsonFilename)) {
                gson.toJson(JsonParser.parseString(updated), writer);
            }
        } catch (IOException | RuntimeException e) {
            Log.error("Could not update '" + jsonPath + "' in " + jsonFilename + ": " + e.getMessage());
        }
    }
}
