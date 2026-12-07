package co.com.banistmo.utils;

import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.thucydides.model.environment.SystemEnvironmentVariables;

import java.time.Duration;

public final class ProjectConfiguration {

    private static final EnvironmentSpecificConfiguration CONFIGURATION =
            EnvironmentSpecificConfiguration.from(SystemEnvironmentVariables.currentEnvironmentVariables());

    private ProjectConfiguration() {
    }

    public static String property(String key) {
        return CONFIGURATION.getProperty(key);
    }

    public static Duration seconds(String key) {
        String value = property(key);
        try {
            return Duration.ofSeconds(Long.parseLong(value.trim()));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "Property '" + key + "' must be a whole number of seconds, but was '" + value + "'", e);
        }
    }
}
