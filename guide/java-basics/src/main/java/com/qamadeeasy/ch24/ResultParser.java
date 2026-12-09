package com.qamadeeasy.ch24;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

// #region parser
public class ResultParser {

    public static List<TestResult> read(Path file) throws IOException {
        List<TestResult> results = new ArrayList<>();
        List<String> lines = Files.readAllLines(file);
        for (int i = 1; i < lines.size(); i++) {           // skip the header row
            String line = lines.get(i).trim();
            if (line.isEmpty()) continue;
            String[] parts = line.split(",");
            try {
                TestResult.Status status = TestResult.Status.valueOf(parts[1].trim());
                double seconds = Double.parseDouble(parts[2].trim());
                results.add(new TestResult(parts[0].trim(), status, seconds));
            } catch (IllegalArgumentException | ArrayIndexOutOfBoundsException e) {
                System.out.println("Skipping bad line " + (i + 1) + ": " + line);
            }
        }
        return results;
    }
}
// #endregion
