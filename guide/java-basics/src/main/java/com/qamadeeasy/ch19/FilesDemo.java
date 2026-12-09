package com.qamadeeasy.ch19;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FilesDemo {

    public static void main(String[] args) throws IOException {
        // #region write
        Path folder = Path.of("test-output");
        Files.createDirectories(folder);                      // make the folder if missing
        Path report = folder.resolve("report.txt");

        Files.writeString(report, "LoginTest: PASS\nSearchTest: FAIL\n");
        Files.writeString(report, "CartTest: PASS\n", java.nio.file.StandardOpenOption.APPEND);
        System.out.println("Exists? " + Files.exists(report));
        // #endregion

        // #region read
        List<String> lines = Files.readAllLines(report);
        for (String line : lines) {
            System.out.println("Read: " + line);
        }
        String all = Files.readString(report);
        System.out.println("Characters: " + all.length());
        // #endregion

        // #region where
        System.out.println("Project folder: " + Path.of("").toAbsolutePath().getFileName());
        Files.delete(report);
        System.out.println("Deleted? " + !Files.exists(report));
        // #endregion
    }
}
