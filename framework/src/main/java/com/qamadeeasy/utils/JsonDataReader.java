package com.qamadeeasy.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

/**
 * Reads test data from a JSON file in src/test/resources/testdata.
 * Each file holds a list of rows; each row is a set of name/value pairs.
 */
public final class JsonDataReader {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private JsonDataReader() {}

    public static List<Map<String, String>> readRows(String fileName) {
        String path = "testdata/" + fileName;
        try (
            InputStream in = JsonDataReader.class.getClassLoader().getResourceAsStream(path)
        ) {
            if (in == null) {
                throw new IllegalStateException(
                    "Test data file not found: src/test/resources/" + path
                );
            }
            return MAPPER.readValue(in, new TypeReference<List<Map<String, String>>>() {});
        } catch (IOException e) {
            throw new IllegalStateException("Could not read " + path, e);
        }
    }

    /** Turns the rows into the Object[][] shape a TestNG @DataProvider returns. */
    public static Object[][] asDataProvider(String fileName) {
        List<Map<String, String>> rows = readRows(fileName);
        Object[][] data = new Object[rows.size()][1];
        for (int i = 0; i < rows.size(); i++) {
            data[i][0] = rows.get(i);
        }
        return data;
    }
}
