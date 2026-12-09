package com.qamadeeasy.testng.ch08;

import org.testng.annotations.DataProvider;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

// #region separate
public class TestData {

    @DataProvider(name = "logins")
    public static Object[][] logins() {
        return new Object[][]{
                {"qauser", "Pass@123", "Showing 10 products"},
                {"lockeduser", "Pass@123",
                        "This account is locked. Please contact support"},
                {"qauser", "WrongPass1", "Invalid username or password"},
                {"", "Pass@123", "Username is required"},
        };
    }
    // #endregion

    // #region csv
    @DataProvider(name = "searchCsv")
    public static Iterator<Object[]> searchFromCsv() throws IOException {
        List<Object[]> rows = new ArrayList<>();
        Path csv = Path.of("src/test/resources/search-data.csv");
        List<String> lines = Files.readAllLines(csv);
        for (String line : lines.subList(1, lines.size())) {        // skip the header row
            String[] parts = line.split(",");
            rows.add(new Object[]{parts[0], Integer.parseInt(parts[1])});
        }
        return rows.iterator();
    }
    // #endregion
}
