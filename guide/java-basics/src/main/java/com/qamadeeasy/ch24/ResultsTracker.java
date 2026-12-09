package com.qamadeeasy.ch24;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

// #region main
public class ResultsTracker {

    public static void main(String[] args) throws IOException {
        Path input = Path.of("data", "results.csv");
        List<TestResult> results = ResultParser.read(input);

        Map<TestResult.Status, Integer> counts = new TreeMap<>();
        for (TestResult r : results) {
            counts.put(r.getStatus(), counts.getOrDefault(r.getStatus(), 0) + 1);
        }

        List<String> failed = results.stream()
                .filter(r -> r.getStatus() == TestResult.Status.FAIL)
                .map(TestResult::getName)
                .toList();

        double totalTime = results.stream().mapToDouble(TestResult::getSeconds).sum();
        TestResult slowest = results.stream()
                .max((a, b) -> Double.compare(a.getSeconds(), b.getSeconds()))
                .orElseThrow();

        StringBuilder report = new StringBuilder();
        report.append("Tests read: ").append(results.size()).append("\n");
        report.append("Counts: ").append(counts).append("\n");
        report.append("Failed: ").append(failed).append("\n");
        report.append(String.format("Total time: %.1f s%n", totalTime));
        report.append("Slowest: ").append(slowest.getName()).append("\n");

        System.out.print(report);
        Files.createDirectories(Path.of("test-output"));
        Files.writeString(Path.of("test-output", "summary.txt"), report.toString());
        System.out.println("Summary saved to test-output/summary.txt");
    }
}
// #endregion
