package edu.ccrm.config;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.ZonedDateTime;

public class AppConfig {
    private static final AppConfig INSTANCE = new AppConfig();

    private final Path dataFolder;
    private final String javaVersion = System.getProperty("java.version");

    private AppConfig() {
        // default data folder inside working dir
        this.dataFolder = Paths.get(System.getProperty("user.dir"), "exports");
    }

    public static AppConfig getInstance() { return INSTANCE; }

    public Path getDataFolder() { return dataFolder; }

    public String getJavaVersion() { return javaVersion; }

    public String timestamp() { return ZonedDateTime.now().toString(); }
}
