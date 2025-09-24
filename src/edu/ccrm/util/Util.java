package edu.ccrm.util;

import java.io.IOException;
import java.nio.file.*;

public class Util {
    public static long recursiveDirSize(Path p) throws IOException {
        if (!Files.exists(p)) return 0;
        try (var stream = Files.walk(p)) {
            return stream.filter(Files::isRegularFile).mapToLong(pp -> {
                try { return Files.size(pp); } catch (IOException e) { return 0L; }
            }).sum();
        }
    }
}
