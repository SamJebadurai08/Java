class AppConfig {
    static String appName;
    static String version;
    static int maxUserSessions;

    // Runs once when the class is initialized
    static {
        appName = "Student Portal";
        version = "2.1";
        maxUserSessions = 500;
        System.out.println("Application configuration loaded.");
    }

    static void displayConfig() {
        System.out.println("Application: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum sessions: " + maxUserSessions);
    }

    static boolean supportsVersion(String requestedVersion) {
        return version.equals(requestedVersion);
    }
}

public class ApplicationConfigurationManagement {
    public static void main(String[] args) {
        AppConfig.displayConfig();

        System.out.println("Supports version 2.1? "
                + AppConfig.supportsVersion("2.1"));
        System.out.println("Supports version 3.0? "
                + AppConfig.supportsVersion("3.0"));
    }
}